import React, { useState, useEffect } from "react";
import axios from "axios";

const API_URL = "http://localhost:8080/api/vasps";

function App() {
  const [vasps, setVasps] = useState([]);
  const [searchName, setSearchName] = useState("");
  const [searchAddress, setSearchAddress] = useState("");
  const [newVasp, setNewVasp] = useState({ vaspName: "" });
  const [newAddress, setNewAddress] = useState({ address: "", network: "", vaspId: "" });

  const fetchVasps = async () => {
    const res = await axios.get(API_URL);
    setVasps(res.data);
  };

  useEffect(() => {
    fetchVasps();
  }, []);

  const searchByName = async () => {
    const res = await axios.get(`${API_URL}/searchByName?name=${searchName}`);
    setVasps(res.data);
  };

  const searchByAddress = async () => {
    const res = await axios.get(`${API_URL}/searchByAddress?address=${searchAddress}`);
    setVasps(res.data);
  };

  const addVasp = async () => {
    await axios.post(API_URL, newVasp);
    setNewVasp({ vaspName: "" });
    fetchVasps();
  };

  const addAddress = async () => {
    await axios.post(`${API_URL}/${newAddress.vaspId}/address`, newAddress);
    setNewAddress({ address: "", network: "", vaspId: "" });
    fetchVasps();
  };

  return (
    <div className="p-4">
      <h1>VASP Directory</h1>

      <div>
        <input
          placeholder="Search by Vasp Name"
          value={searchName}
          onChange={(e) => setSearchName(e.target.value)}
        />
        <button onClick={searchByName}>Search</button>

        <input
          placeholder="Search by Blockchain Address"
          value={searchAddress}
          onChange={(e) => setSearchAddress(e.target.value)}
        />
        <button onClick={searchByAddress}>Search</button>

        <button onClick={fetchVasps}>Show All</button>
      </div>

      <h2>Add New Vasp</h2>
      <input
        placeholder="Vasp Name"
        value={newVasp.vaspName}
        onChange={(e) => setNewVasp({ vaspName: e.target.value })}
      />
      <button onClick={addVasp}>Add Vasp</button>

      <h2>Add New Address</h2>
      <input
        placeholder="Vasp ID"
        value={newAddress.vaspId}
        onChange={(e) => setNewAddress({ ...newAddress, vaspId: e.target.value })}
      />
      <input
        placeholder="Address"
        value={newAddress.address}
        onChange={(e) => setNewAddress({ ...newAddress, address: e.target.value })}
      />
      <input
        placeholder="Network"
        value={newAddress.network}
        onChange={(e) => setNewAddress({ ...newAddress, network: e.target.value })}
      />
      <button onClick={addAddress}>Add Address</button>

      <h2>Vasps List</h2>
      <ul>
        {vasps.map((v) => (
          <li key={v.vaspId}>
            <b>{v.vaspName}</b> (ID: {v.vaspId})
            <ul>
              {v.blockchainAddresses?.map((a) => (
                <li key={a.id}>
                  {a.address} [{a.network}]
                </li>
              ))}
            </ul>
          </li>
        ))}
      </ul>
    </div>
  );
}

export default App;
