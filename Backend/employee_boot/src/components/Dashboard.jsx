import React, { useEffect, useState } from 'react'
import { deleteEmployee, fetchAllEmployees } from '../services/api'
import { Link, useNavigate } from 'react-router-dom'

const Dashboard = () => {
let naviagte=useNavigate();
  const [employees, setEmployees] = useState([])

  useEffect(() => {
    fetchAllEmployees()
      .then((res) => {
        console.log("Employee fetched:", res.data)
        setEmployees(res.data)   // ✅ update state
      })
      .catch((err) => {
        console.error("Error fetching employees:", err)
      })
  }, [])

function handleDelete(id){
     deleteEmployee(id).then((res)=>{
        if(res.status==200){
            window.location.reload();
        }

     })
     .catch((err)=>{
        if(res.data==400){
            console.log(err.res.data.msg)
        }
     });
    
}




  return (
    <>
  

      <table className="table table-bordered table-striped table-hover">
        <thead>
          <tr className="table-dark">
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Phone</th>
            <th>Department</th>
            <th>Actions</th>
          </tr>
        </thead>

        <tbody>
          {employees.map((emp) => (
            <tr key={emp.id}>
              <td>{emp.id}</td>
              <td>{emp.name}</td>
              <td>{emp.email}</td>
              <td>{emp.phone}</td>
              <td>{emp.dept}</td>
              <td>
                <button className="btn btn-danger" onClick={()=>{handleDelete(emp.id)}}>Delete</button>
                  <Link to={`/update/${emp.id}`} className="btn btn-primary">Update</Link>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
       
    </>
  )
}

export default Dashboard
 
     
  