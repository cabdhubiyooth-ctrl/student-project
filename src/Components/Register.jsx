import React, { useState } from "react";
import axios from "axios";
import './Register.css'

export default function Register() {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [msg, setMsg] = useState("");

  const submit = async (e) => {
    e.preventDefault();
    try {
      const res = await axios.post(
        "http://localhost:8082/api/auth/register",
        { username, password },
        { withCredentials: true } // include cookies for backend
      );
      setMsg(res.data.message);
    } catch (err) {
      setMsg(err.response?.data?.message || "Error registering user");
    }
  };

  return (
    <form onSubmit={submit}>
      <h3>Register</h3>
      <input
        value={username}
        onChange={(e) => setUsername(e.target.value)}
        placeholder="Username"
      />
      <input
        value={password}
        onChange={(e) => setPassword(e.target.value)}
        placeholder="Password"
        type="password"
      />
      <button type="submit">Register</button>
      <div>{msg}</div>
    </form>
  );
}
