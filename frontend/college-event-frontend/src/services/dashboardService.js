import api from "../api/axiosConfig";

const dashboardService = {

  getStats: async () => {

    const response =
      await api.get(
        "/dashboard/stats"
      );

    return response.data;
  }

};

export default dashboardService;