import React from 'react'
import { Outlet, Link } from 'react-router-dom'
import AppBar from '@mui/material/AppBar'
import Toolbar from '@mui/material/Toolbar'
import Typography from '@mui/material/Typography'
import Container from '@mui/material/Container'
import Box from '@mui/material/Box'

// Assume you store the logged-in role in localStorage or context
// Example: localStorage.setItem('role', 'admin')
export default function App() {
  const role = localStorage.getItem('role') // 'student' | 'staff' | 'admin'

  return (
    <div>
      <AppBar position="static">
        <Toolbar>
          <Typography variant="h6" component="div" sx={{ flexGrow: 1 }}>
            School Equipment Lending
          </Typography>

          <Box sx={{ '& > a': { color: '#fff', textDecoration: 'none', marginLeft: 2 } }}>
            <Link to='/'>Login</Link>
            <Link to='/dashboard'>Dashboard</Link>

            {/* Student: My Requests */}
            {role === 'student' && <Link to='/my-requests'>My Requests</Link>}

            {/* Admin: Manage Equipment */}
            {role === 'admin' && <Link to='/manage-equipment'>Manage Equipment</Link>}

            {/* Staff/Admin: Manage Requests */}
            {(role === 'staff' || role === 'admin') && (
              <Link to='/manage-requests'>Manage Requests</Link>
            )}
          </Box>
        </Toolbar>
      </AppBar>

      <Container sx={{ mt: 4 }}>
        <Outlet />
      </Container>
    </div>
  )
}
