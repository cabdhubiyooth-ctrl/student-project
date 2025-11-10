import { useEffect, useState } from 'react'
import axios from "axios";
import './Student.css'

function Student() {
  const [users,setUsers]=useState([]);
  const [filerusers,setFilteredUsers]=useState([]);
  const [modelopen, setModalopen]=useState(false);
  const [userData, setUserData]=useState({rollno:"",name:"",gender:"",technology:""})


  const getAllUsers = async () =>{
    await axios.get("http://localhost:8082/api/public/students").then((res) =>{
      console.log(res.data);
      setUsers(res.data);
      setFilteredUsers(res.data);
    });
  }

  useEffect(()=>{
    getAllUsers();
  },[])

 
  const handleSearch = (e) => {
    const SearchText =  e.target.value.toLowerCase();
    const filteredUsers = users.filter((u) =>
      u.name.toLowerCase().includes(SearchText) || 
      (u.technology && u.technology.toLowerCase().includes(SearchText))
    );
    setFilteredUsers(filteredUsers);
  };

  
  const DeleteFun = async (rollno) => {
    const rno = parseInt(rollno);
    try {
      await axios.delete(`http://localhost:8082/api/public/students/${rno}`);
      alert("Student Deleted Successfully");
      setFilteredUsers(filerusers.filter(user => user.rollno !== rno));
      setUsers(users.filter(user => user.rollno !== rno));
    } catch (error) {
      console.error("Error deleting student:", error);
    }
  };


  const Closemodal = () => {
    setModalopen(false);
    setUserData({ rollno: "", name: "", gender: "", technology: "" });
  };

 
  const handleAddRecord = () =>{
    setUserData({rollno:"", name:"", gender:"", technology:""});
    setModalopen(true);
  };

  
  const handleUpdateRecord = (user) =>{
    setUserData(user);
    setModalopen(true);
  };

  const Handledata = (e) =>{
    setUserData({...userData,[e.target.name]:e.target.value});
  };

 
  const handleSubmit = async (e) =>{
    e.preventDefault();
    try {
      if(userData.rollno && users.find(u => u.rollno === parseInt(userData.rollno))){
        // UPDATE
        await axios.put(`http://localhost:8082/api/public/students/${userData.rollno}`, userData);
        alert("Student Updated Successfully");
      } else {
        // ADD
        await axios.post('http://localhost:8082/api/public/students', userData);
        alert("Student Added Successfully");
      }
      getAllUsers();
      Closemodal();
    } catch (err) {
      console.error("Error saving student:", err);
    }
  };

  return (
    <>
      <div className='container'>
        <h3>CRUD Application With React And Java SpringBoot</h3>
        <div className="input-search">
          <button className='btn blue' onClick={handleAddRecord}>Add Record</button>
        </div>
        <table className='table'>
          <thead>
            <tr>
              <th>S.No</th>
              <th>Name</th>
              <th>Gender</th>
              <th>Technology</th>
              <th>Edit</th>
              <th>Delete</th>
            </tr>
          </thead>
          <tbody>
            {filerusers && filerusers.map((user,index) =>{
              return (
                <tr key={user.rollno}>
                  <td>{index + 1}</td>
                  <td>{user.name}</td>
                  <td>{user.gender}</td>
                  <td>{user.technology}</td>
                  <td>
                    <button className="btn blue" onClick={() => handleUpdateRecord(user)}>
                      Edit
                    </button>
                  </td>
                  <td>
                    <button className='btn red' onClick={() => DeleteFun(user.rollno)}>Delete</button>
                  </td>
                </tr>
              );
            })}
          </tbody>
        </table>

        { modelopen && (
          <div className='CreateUser'>
            <div className="CreateUserContainer">
              <span className="close" onClick={Closemodal}>&times;</span>
              <h2>{userData.rollno ? "Update Record" : "Add Record"}</h2>
              
              <div className="input-record">
                <label>Roll No</label>
                <input type="text" name="rollno" value={userData.rollno} onChange={Handledata}/>
              </div>

              <div className="input-record">
                <label>Full Name</label>
                <input type="text" name="name" value={userData.name} onChange={Handledata}/>
              </div>
              
              <div className="input-record">
                <label>Gender</label>
                <input type="text" name="gender" value={userData.gender} onChange={Handledata} />
              </div>
            
              <div className="input-record">
                <label>Technology</label>
                <input type="text" name="technology" value={userData.technology} onChange={Handledata} />
              </div>

              <button className='btn blue' onClick={handleSubmit}>
                {userData.rollno && users.find(u => u.rollno === parseInt(userData.rollno)) 
                  ? "Update User" 
                  : "Add User"}
              </button>
            </div>
          </div>
        )}
      </div>
    </>
  )
}

export default Student
