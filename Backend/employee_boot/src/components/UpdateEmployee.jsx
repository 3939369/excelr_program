 import React, { useRef, useState } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import { updateEmployee } from '../services/api';

const UpdateEmployee = () => {

  const nameRef = useRef();
  const phoneRef = useRef();
  const emailRef = useRef();
  const departmentRef = useRef();

  const navigate = useNavigate();
  const { id } = useParams();  
//   let [empdata,setEmpdata]=useState([]);

//   useEffect(()=>{

//   })

  function handleUpdate(id) {
    const empdata = {
      name: nameRef.current.value,
      email: emailRef.current.value,
      phone: phoneRef.current.value,
      dept: departmentRef.current.value
    };

    updateEmployee(id, empdata)
      .then((res) => {
        if (res.status === 200) {
          alert("Employee updated successfully");
          navigate("/dashboard");
        }
      })
      .catch((err) => {
        if (err.response && err.response.status === 400) {
          console.log(err.response.data);
        }
      });
  }

  return (
    <>
      <form>
        <label>Name:</label>
        <input type="text" ref={nameRef}   /><br />

        <label>Email:</label>
        <input type="text" ref={emailRef} /><br />

        <label>Phone:</label>
        <input type="text" ref={phoneRef}  /><br />

        <label>Department:</label>
        <input type="text" ref={departmentRef} /><br />
      </form>

      <button
        type="button"
        className="btn btn-primary"
        onClick={()=>{`handleUpdate${id}`}}
      >
        Update
      </button>
    </>
  );
};

export default UpdateEmployee
