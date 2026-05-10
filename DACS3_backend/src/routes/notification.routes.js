const express = require("express");
const router = express.Router();
const { Notification, User } = require("../models");

// API lấy tất cả thông báo cho Admin
router.get("/admin/all", async (req, res) => {
  try {
    const notis = await Notification.findAll({
      include: [{ model: User, attributes: ["full_name", "email"] }],
      order: [["created_at", "DESC"]],
    });
    res.json({ success: true, data: notis });
  } catch (error) {
    res.status(500).json({ success: false, message: error.message });
  }
});

// API gửi thông báo mới
router.post("/send", async (req, res) => {
  try {
    const { user_id, title, body, type } = req.body;
    const newNoti = await Notification.create({ user_id, title, body, type });
    res.json({ success: true, data: newNoti });
  } catch (error) {
    res.status(500).json({ success: false, message: error.message });
  }
});

module.exports = router;
