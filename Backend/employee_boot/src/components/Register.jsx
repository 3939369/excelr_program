import React, { useRef, useState } from 'react'
import { employeeRegister } from '../services/api'
import { Navigate, useNavigate } from 'react-router-dom'
const Register = () => {
    let emailRef=useRef()
    let nameRef=useRef()
    let phoneRef=useRef()
    let deptRef=useRef()
    let [msg,setMsg]=useState(" ");
    let navigate=useNavigate();


    function handleSubmit(e){
        e.preventDefault();
        let empData={
            id:0,
            name:nameRef.current.value,
            email:emailRef.current.value,
            phone:phoneRef.current.value,
            dept:deptRef.current.value
        }
        employeeRegister(empData)
           .then((res)=>{
            alert('Employee Registered Sucessfully')
            if(res.status===201){
                console.log(res.data)
                navigate("/dashboard")
            }
        })
        .catch((err)=>{
            alert('Error in Employee Registration')
            if(err.status===400){
                setMsg(err.response.data||"your data is already exist pls try with another data");
            }
        });
    }


  return (
   <>
   {msg && <div>{msg}</div>}


 <div className="container"></div>
 <h2> Register Form</h2>
 <label htmlFor="name">Name</label>
 <input type="text" id="name"  ref={nameRef}/>
 <br />
 <label htmlFor="email">Email</label>
<input type="text" id="email" ref={emailRef}/>
<br />
<label htmlFor="dept">Department:</label>
<input type="text" id="dept" ref={deptRef} />
<br />
<label htmlFor="phone">Phone:</label>
<input type="text" id="phone" ref={phoneRef} />
<br />
<button onClick={handleSubmit}>Register</button>
<br />

   </>
  )
}

export default Register