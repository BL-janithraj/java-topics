const BASE_URL = "http://localhost:3000/employeePayroll";

const httpService = {
  get() {
    return fetch(BASE_URL).then(res => res.json());
  },

  post(data) {
    return fetch(BASE_URL, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(data)
    }).then(res => res.json());
  },

  put(id, data) {
    return fetch(`${BASE_URL}/${id}`, {
      method: "PUT",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(data)
    }).then(res => res.json());
  },

  delete(id) {
    return fetch(`${BASE_URL}/${id}`, {
      method: "DELETE"
    });
  }
};
