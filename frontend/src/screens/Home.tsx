import React from 'react';
import { useNavigate } from 'react-router-dom';

import logo from '../assets/logo.svg';
import Header from '../shared/header';

const Home: React.FC = () => {
  const navigate = useNavigate();
  return (
    <div className="App">
      <Header />
      <header className="App-header">  
        <img src={logo} className="App-logo" alt="logo" />
        <p>
          Edit <code>src/App.tsx</code> and save to reload.
        </p>
        <a
          className="App-link"
          href="https://reactjs.org"
          target="_blank"
          rel="noopener noreferrer"
        >
          Learn React
        </a>
      </header>
    </div>
  );
};

export default Home;
