import React, { useEffect, useState } from "react";
import axios from "axios";

export default function ManageRequests() {
  const [requests, setRequests] = useState([]);

  useEffect(() => {
    fetchRequests();
  }, []);

  const fetchRequests = async () => {
    try {
      const res = await axios.get("http://localhost:8080/api/requests/all");
      setRequests(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  const updateStatus = async (id, newStatus) => {
    try {
      await axios.patch(`http://localhost:8080/api/requests/${id}/status`, {
        status: newStatus,
      });
      fetchRequests(); // refresh list
    } catch (err) {
      console.error(err);
    }
  };

  return (
    <div className="container">
      <h2>Manage Borrow/Return Requests</h2>
      <table border="1" cellPadding="8" style={{ width: "100%" }}>
        <thead>
          <tr>
            <th>Student</th>
            <th>Equipment</th>
            <th>Request Type</th>
            <th>Status</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {requests.map((req) => (
            <tr key={req.id}>
              <td>{req.studentName}</td>
              <td>{req.equipmentName}</td>
              <td>{req.type}</td>
              <td>{req.status}</td>
              <td>
                {req.status === "PENDING" && (
                  <>
                    <button onClick={() => updateStatus(req.id, "APPROVED")}>
                      Approve
                    </button>
                    <button onClick={() => updateStatus(req.id, "REJECTED")}>
                      Reject
                    </button>
                  </>
                )}
                {req.status === "APPROVED" && (
                  <button onClick={() => updateStatus(req.id, "RETURNED")}>
                    Mark Returned
                  </button>
                )}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
