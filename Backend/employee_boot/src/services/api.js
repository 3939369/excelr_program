import axios from "axios";

let API="http://localhost:8080";
export const employeeRegister=async(employeeData)=>{
    let response=await axios.post(`${API}/save`,employeeData);
    return response;
};
export const fetchAllEmployees=async()=>{
    let response=await axios.get(`${API}/fetchAll`)
    return response;

}

 export const deleteEmployee = async (id) => {
  const response = await axios.delete(`${API}/delete/${id}`);
  return response;
};
export const updateEmployee = async(id)=>{
    let response= await axios.put(`${API}/update/${id}`);
    return response;
}
