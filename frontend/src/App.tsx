import React from 'react';
import './App.css';
import { Route, Routes, Navigate } from 'react-router-dom';

import Home from './screens/Home';
import Login from './screens/login/login';
import Signup from './screens/signup/signup';

const App: React.FC = () => {
  return (
    <>
      <Routes>
        <Route index element={<Home />} />
        <Route path="/home" element={<Navigate to="/" replace />} />
        <Route path="/signup" element={<Signup />} />
        <Route path="/login" element={<Login />} />
      </Routes>
    </>
  );
};

export default App;
