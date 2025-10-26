import { useState, useEffect } from 'react';
import { Toaster } from './components/ui/sonner';
import { toast } from 'sonner';
import SmartShelfLogin from './components/SmartShelfLogin';
import SmartShelfSignup from './components/SmartShelfSignup';
import ForgotPasswordPage from './components/ForgotPasswordPage';
import VerificationPage from './components/VerificationPage';
import VerifiedPage from './components/VerifiedPage';
import ResetPasswordPage from './components/ResetPasswordPage';
import NewDashboard from './components/NewDashboard';
import NewInventoryPage from './components/NewInventoryPage';
import { authAPI, inventoryAPI, storage } from './services/api';

export type User = {
  id: string;
  fullName: string;
  email: string;
  companyName: string;
  contactNumber: string;
  role: string;
  warehouseLocation: string;
};

export type InventoryItem = {
  id: string;
  name: string;
  sku: string;
  category: string;
  quantity: number;
  minStock: number;
  maxStock: number;
  price: number;
  supplier: string;
  lastRestocked: string;
  status: 'In Stock' | 'Low Stock' | 'Out of Stock' | 'Overstocked';
  forecastDemand?: number;
  autoRestockEnabled: boolean;
};

type Page = 'login' | 'signup' | 'forgot-password' | 'verification' | 'verified' | 'reset-password' | 'dashboard' | 'inventory';

function App() {
  const [currentPage, setCurrentPage] = useState<Page>('login');
  const [user, setUser] = useState<User | null>(null);
  const [resetEmail, setResetEmail] = useState('');
  const [inventoryItems, setInventoryItems] = useState<InventoryItem[]>([]);
  const [isLoading, setIsLoading] = useState(false);

  // Load user and inventory on mount
  useEffect(() => {
    const storedUser = storage.getUser();
    const token = storage.getToken();
    
    if (storedUser && token) {
      setUser(storedUser);
      setCurrentPage('dashboard');
      loadInventory(token);
    }
  }, []);

  const loadInventory = async (token: string) => {
    try {
      const items = await inventoryAPI.getAll(token);
      setInventoryItems(items);
    } catch (error) {
      console.error('Failed to load inventory:', error);
      toast.error('Failed to load inventory items');
    }
  };

  const handleLogin = async (email: string, password: string) => {
    setIsLoading(true);
    try {
      const response = await authAPI.login(email, password);
      
      // Store token and user data
      storage.setToken(response.token);
      storage.setUser(response.user);
      
      setUser(response.user);
      setCurrentPage('dashboard');
      
      // Load inventory
      await loadInventory(response.token);
      
      toast.success('Welcome back!');
    } catch (error) {
      console.error('Login failed:', error);
      toast.error('Invalid credentials. Please try again.');
    } finally {
      setIsLoading(false);
    }
  };

  const handleSignup = async (userData: Omit<User, 'id'> & { password: string }) => {
    setIsLoading(true);
    try {
      const response = await authAPI.signup({
        fullName: userData.fullName,
        companyName: userData.companyName,
        email: userData.email,
        contactNumber: userData.contactNumber,
        password: userData.password,
        role: userData.role,
        warehouseLocation: userData.warehouseLocation
      });
      
      // Store token and user data
      storage.setToken(response.token);
      storage.setUser(response.user);
      
      toast.success('Account created successfully!');
      setCurrentPage('login');
    } catch (error: any) {
      console.error('Signup failed:', error);
      toast.error(error.message || 'Signup failed. Please try again.');
    } finally {
      setIsLoading(false);
    }
  };

  const handleLogout = () => {
    storage.clear();
    setUser(null);
    setInventoryItems([]);
    setCurrentPage('login');
    toast.success('Logged out successfully');
  };

  const handleNavigate = (page: Page) => {
    setCurrentPage(page);
  };

  // CRUD Operations
  const handleAddItem = async (item: Omit<InventoryItem, 'id'>) => {
    const token = storage.getToken();
    if (!token) {
      toast.error('Please login first');
      return;
    }

    try {
      const newItem = await inventoryAPI.create(token, item);
      setInventoryItems([...inventoryItems, newItem]);
      toast.success('Item added successfully!');
    } catch (error) {
      console.error('Failed to add item:', error);
      toast.error('Failed to add item');
    }
  };

  const handleUpdateItem = async (id: string, updates: Partial<InventoryItem>) => {
    const token = storage.getToken();
    if (!token) {
      toast.error('Please login first');
      return;
    }

    try {
      const updatedItem = await inventoryAPI.update(token, id, updates as any);
      setInventoryItems(items =>
        items.map(item => (item.id === id ? updatedItem : item))
      );
      toast.success('Item updated successfully!');
    } catch (error) {
      console.error('Failed to update item:', error);
      toast.error('Failed to update item');
    }
  };

  const handleDeleteItem = async (id: string) => {
    const token = storage.getToken();
    if (!token) {
      toast.error('Please login first');
      return;
    }

    try {
      await inventoryAPI.delete(token, id);
      setInventoryItems(items => items.filter(item => item.id !== id));
      toast.success('Item deleted successfully!');
    } catch (error) {
      console.error('Failed to delete item:', error);
      toast.error('Failed to delete item');
    }
  };

  return (
    <>
      {currentPage === 'login' && (
        <SmartShelfLogin
          onLogin={handleLogin}
          onNavigateToSignup={() => handleNavigate('signup')}
          onNavigateToForgotPassword={() => handleNavigate('forgot-password')}
        />
      )}

      {currentPage === 'signup' && (
        <SmartShelfSignup
          onSignup={handleSignup}
          onNavigateToLogin={() => handleNavigate('login')}
        />
      )}

      {currentPage === 'forgot-password' && (
        <ForgotPasswordPage
          onNavigateToLogin={() => handleNavigate('login')}
          onNavigateToVerification={(email) => {
            setResetEmail(email);
            handleNavigate('verification');
          }}
        />
      )}

      {currentPage === 'verification' && (
        <VerificationPage
          email={resetEmail}
          onNavigateBack={() => handleNavigate('forgot-password')}
          onNavigateToVerified={() => handleNavigate('verified')}
        />
      )}

      {currentPage === 'verified' && (
        <VerifiedPage
          onNavigateToResetPassword={() => handleNavigate('reset-password')}
        />
      )}

      {currentPage === 'reset-password' && (
        <ResetPasswordPage
          onNavigateToLogin={() => handleNavigate('login')}
        />
      )}

      {currentPage === 'dashboard' && user && (
        <NewDashboard
          user={user}
          inventoryItems={inventoryItems}
          onNavigate={handleNavigate}
          onLogout={handleLogout}
        />
      )}

      {currentPage === 'inventory' && user && (
        <NewInventoryPage
          user={user}
          inventoryItems={inventoryItems}
          onNavigate={handleNavigate}
          onLogout={handleLogout}
          onAddItem={handleAddItem}
          onUpdateItem={handleUpdateItem}
          onDeleteItem={handleDeleteItem}
        />
      )}

      <Toaster position="top-center" />
    </>
  );
}

export default App;