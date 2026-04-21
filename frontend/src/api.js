const BASE_URL = "http://localhost:8080/api/cars";

async function request(url, options = {}) {
  const res = await fetch(url, {
    headers: { "Content-Type": "application/json" },
    ...options
  });

  if (!res.ok) {
    const errorBody = await res.text();
    throw new Error(errorBody || "请求失败");
  }

  if (res.status === 204) {
    return null;
  }

  return res.json();
}

export function getCars() {
  return request(BASE_URL);
}

export function createCar(payload) {
  return request(BASE_URL, {
    method: "POST",
    body: JSON.stringify(payload)
  });
}

export function updateCar(id, payload) {
  return request(`${BASE_URL}/${id}`, {
    method: "PUT",
    body: JSON.stringify(payload)
  });
}

export function deleteCar(id) {
  return request(`${BASE_URL}/${id}`, {
    method: "DELETE"
  });
}
