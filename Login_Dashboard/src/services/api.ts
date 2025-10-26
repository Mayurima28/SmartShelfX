const API_BASE_URL = 'http://localhost:8080/api';

// Auth API
export const authAPI = {
  login: async (username: string, password: string) => {
    const response = await fetch(`${API_BASE_URL}/login`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ username, password })
    });
    
    if (!response.ok) {
      throw new Error('Login failed');
    }
    
    return response.json();
  },

  signup: async (userData: {
    fullName: string;
    companyName: string;
    email: string;
    contactNumber: string;
    password: string;
    role: string;
    warehouseLocation: string;
  }) => {
    const response = await fetch(`${API_BASE_URL}/signup`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(userData)
    });
    
    if (!response.ok) {
      const error = await response.text();
      throw new Error(error || 'Signup failed');
    }
    
    return response.json();
  }
};

// Inventory API
export const inventoryAPI = {
  getAll: async (token: string) => {
    const response = await fetch(`${API_BASE_URL}/inventory`, {
      headers: { 
        'Authorization': `Bearer ${token}`,
        'Content-Type': 'application/json'
      }
    });
    
    if (!response.ok) {
      throw new Error('Failed to fetch inventory');
    }
    
    return response.json();
  },

  create: async (token: string, item: {
    name: string;
    sku: string;
    category: string;
    quantity: number;
    minStock: number;
    maxStock: number;
    price: number;
    supplier: string;
    autoRestockEnabled: boolean;
  }) => {
    const response = await fetch(`${API_BASE_URL}/inventory`, {
      method: 'POST',
      headers: {
        'Authorization': `Bearer ${token}`,
        'Content-Type': 'application/json'
      },
      body: JSON.stringify(item)
    });
    
    if (!response.ok) {
      throw new Error('Failed to create item');
    }
    
    return response.json();
  },

  update: async (token: string, id: string, item: {
    name: string;
    sku: string;
    category: string;
    quantity: number;
    minStock: number;
    maxStock: number;
    price: number;
    supplier: string;
    autoRestockEnabled: boolean;
  }) => {
    const response = await fetch(`${API_BASE_URL}/inventory/${id}`, {
      method: 'PUT',
      headers: {
        'Authorization': `Bearer ${token}`,
        'Content-Type': 'application/json'
      },
      body: JSON.stringify(item)
    });
    
    if (!response.ok) {
      throw new Error('Failed to update item');
    }
    
    return response.json();
  },

  delete: async (token: string, id: string) => {
    const response = await fetch(`${API_BASE_URL}/inventory/${id}`, {
      method: 'DELETE',
      headers: {
        'Authorization': `Bearer ${token}`,
        'Content-Type': 'application/json'
      }
    });
    
    if (!response.ok) {
      throw new Error('Failed to delete item');
    }
    
    return response.text();
  }
};

// Storage helpers
export const storage = {
  setToken: (token: string) => localStorage.setItem('token', token),
  getToken: () => localStorage.getItem('token'),
  removeToken: () => localStorage.removeItem('token'),
  setUser: (user: any) => localStorage.setItem('user', JSON.stringify(user)),
  getUser: () => {
    const user = localStorage.getItem('user');
    return user ? JSON.parse(user) : null;
  },
  removeUser: () => localStorage.removeItem('user'),
  clear: () => {
    localStorage.removeItem('token');
    localStorage.removeItem('user');
  }
};
