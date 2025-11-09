import React, { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import Avatar from '@mui/material/Avatar'
import Button from '@mui/material/Button'
import TextField from '@mui/material/TextField'
import Box from '@mui/material/Box'
import LockOutlinedIcon from '@mui/icons-material/LockOutlined'
import Typography from '@mui/material/Typography'
import Paper from '@mui/material/Paper'
import api from '../api'

export default function Login() {
  const [username, setUsername] = useState('admin')
  const [password, setPassword] = useState('adminpass')
  const [error, setError] = useState('')
  const nav = useNavigate()

  const submit = async (e) => {
    e.preventDefault();
    setError('');
    try {
      const res = await api.post('/auth/login', { username, password });
      if (res.data && res.data.token) {
        localStorage.setItem('token', res.data.token);
        localStorage.setItem('userId', res.data.id);      // ✅ store user ID
        localStorage.setItem('role', res.data.role);      // ✅ store user role
        localStorage.setItem('username', res.data.username); // optional
        nav('/dashboard');
      } else {
        setError('Login failed: no token returned');
      }
    } catch (err) {
      setError('Login failed: ' + (err.response?.data?.error || err.message));
    }
  }

  return (
    <Paper elevation={3} sx={{ maxWidth: 480, margin: 'auto', p: 4 }}>
      <Box sx={{ display: 'flex', flexDirection: 'column', alignItems: 'center' }}>
        <Avatar sx={{ m: 1, bgcolor: 'secondary.main' }}>
          <LockOutlinedIcon />
        </Avatar>
        <Typography component="h1" variant="h5">Sign in</Typography>
        <Box component="form" onSubmit={submit} sx={{ mt: 1, width: '100%' }}>
          <TextField margin="normal" required fullWidth label="Username"
            value={username} onChange={e => setUsername(e.target.value)} />
          <TextField margin="normal" required fullWidth label="Password" type="password"
            value={password} onChange={e => setPassword(e.target.value)} />
          {error && <Typography color="error" variant="body2">{error}</Typography>}
          <Button type="submit" fullWidth variant="contained" sx={{ mt: 3 }}>
            Login
          </Button>
        </Box>
      </Box>
    </Paper>
  )
}
