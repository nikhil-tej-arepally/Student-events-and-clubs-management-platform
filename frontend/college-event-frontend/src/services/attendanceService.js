
import api from "../api/axiosConfig";

const attendanceService = {

  markAttendance: async (userId, eventId) => {
    try {
      const response = await api.post(
        `/attendance/user/${userId}/event/${eventId}`
      );

      return response.data;

    } catch (error) {
      console.error(
        "Attendance Error:",
        error.response?.status,
        error.response?.data
      );

      throw error;
    }
  },

  getAttendanceForEvent: async (eventId) => {
    const response = await api.get(
      `/attendance/event/${eventId}`
    );

    return response.data;
  },

  getMyAttendance: async () => {
    const response = await api.get("/attendance/my");

    return response.data;
  }

};

export default attendanceService;
