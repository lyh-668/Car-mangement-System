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

export function getCars(keyword, status, signal) {
  let url = BASE_URL;
  const params = [];
  if (keyword && keyword.trim()) {
    params.push(`keyword=${encodeURIComponent(keyword.trim())}`);
  }
  if (status && status.trim()) {
    params.push(`status=${encodeURIComponent(status.trim())}`);
  }
  if (params.length > 0) {
    url += `?${params.join('&')}`;
  }
  const options = {};
  if (signal) {
    options.signal = signal;
  }
  return request(url, options);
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
