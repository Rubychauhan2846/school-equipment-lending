import React, { useEffect, useState } from 'react'
import api from '../api'
import {
  Typography, Paper, Table, TableBody, TableCell, TableContainer, TableHead, TableRow,
  Box, Button, TextField, MenuItem, Select, FormControl, InputLabel
} from '@mui/material'
import { useNavigate } from 'react-router-dom'

export default function Dashboard() {
  const [items, setItems] = useState([])
  const [category, setCategory] = useState('')
  const [available, setAvailable] = useState('')
  const [role, setRole] = useState(localStorage.getItem('role') || 'ADMIN')
  const nav = useNavigate()

  const loadEquipment = () => {
    let query = '/equipment/search?'
    if (category) query += `category=${category}&`
    if (available !== '') query += `available=${available}`
    api.get(query).then(r => setItems(r.data)).catch(e => console.error(e))
  }

  useEffect(() => { loadEquipment() }, [category, available])

  const logout = () => {
    localStorage.removeItem('token')
    localStorage.removeItem('role')
    nav('/')
  }

const handleRequest = async (equipmentId) => {
  const studentId = localStorage.getItem("userId") || 2; // example student ID
  const startDate = prompt("Enter start date (YYYY-MM-DD):");
  const endDate = prompt("Enter end date (YYYY-MM-DD):");

  try {
    await api.post("/requests", {
      equipment: { id: equipmentId },
      requester: { id: studentId },
      fromDate: startDate,
      toDate: endDate
    });
    alert("Request submitted successfully!");
  } catch (err) {
    alert(err.response?.data || "Error while creating request");
  }
};

  const borrowItem = async (id) => {
    try {
      await api.post('/requests', {
        equipment: { id },
        fromDate: new Date().toISOString().split('T')[0],
        toDate: new Date(Date.now() + 3 * 24 * 60 * 60 * 1000).toISOString().split('T')[0]
      })
      alert('Request sent!')
    } catch (err) {
      alert(err.response?.data || 'Request failed')
    }
  }

  return (
    <Box>
      <Box sx={{ display: 'flex', justifyContent: 'space-between', mb: 2 }}>
        <Typography variant='h5'>Dashboard ({role})</Typography>
        <Button variant='outlined' color='secondary' onClick={logout}>Logout</Button>
      </Box>

      <Paper sx={{ p: 2, mb: 2 }}>
        <Typography variant='h6'>Search / Filter</Typography>
        <Box sx={{ display: 'flex', gap: 2, mt: 1 }}>
          <FormControl>
            <InputLabel>Category</InputLabel>
            <Select value={category} onChange={e => setCategory(e.target.value)} sx={{ width: 180 }}>
              <MenuItem value=''>All</MenuItem>
              <MenuItem value='Sports'>Sports</MenuItem>
              <MenuItem value='Lab'>Lab</MenuItem>
              <MenuItem value='Media'>Media</MenuItem>
            </Select>
          </FormControl>
          <FormControl>
            <InputLabel>Availability</InputLabel>
            <Select value={available} onChange={e => setAvailable(e.target.value)} sx={{ width: 180 }}>
              <MenuItem value=''>All</MenuItem>
              <MenuItem value={true}>Available</MenuItem>
              <MenuItem value={false}>Unavailable</MenuItem>
            </Select>
          </FormControl>
          <Button variant='contained' onClick={loadEquipment}>Search</Button>
        </Box>
      </Paper>

      <Paper sx={{ p: 2 }}>
        <Typography variant='h6'>Equipment List</Typography>
        <TableContainer>
          <Table>
            <TableHead>
              <TableRow>
                <TableCell>Name</TableCell>
                <TableCell>Category</TableCell>
                <TableCell>Condition</TableCell>
                <TableCell>Qty</TableCell>
                <TableCell>Available</TableCell>
                <TableCell>Action</TableCell>
              </TableRow>
            </TableHead>
            <TableBody>
              {items.map(i => (
                <TableRow key={i.id}>
                  <TableCell>{i.name}</TableCell>
                  <TableCell>{i.category}</TableCell>
                  <TableCell>{i.conditionStatus}</TableCell>
                  <TableCell>{i.quantity}</TableCell>
                  <TableCell>{i.availableQuantity}</TableCell>
                  <TableCell>
                    {role === 'ADMIN' ? (
                      <>
                        <Button size='small' color='warning'>Edit</Button>
                        <Button size='small' color='error'>Delete</Button>
                      </>
                    ) : (
                      <Button
                        size='small'
                        variant='outlined'
                        disabled={i.availableQuantity <= 0}
                        onClick={() => borrowItem(i.id)}
                      >
                        Request
                      </Button>
                    )}
                  </TableCell>
                </TableRow>
              ))}
            </TableBody>
          </Table>
        </TableContainer>
      </Paper>
    </Box>
  )
}
