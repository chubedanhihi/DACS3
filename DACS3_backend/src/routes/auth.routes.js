const express = require("express");
const router = express.Router();
const { register, login, getMe } = require("../controllers/auth.controller");
const adminController = require("../controllers/admin.controller"); // THÊM DÒNG NÀY
const { authMiddleware } = require("../middlewares/auth.middleware");

// ─── Routes cho Người dùng (App Android) ─────────────────
router.post("/register", register);
router.post("/login", login);
router.get("/me", authMiddleware, getMe);

// ─── Routes cho Web Admin Portal ────────────────────────
// Các đường dẫn này sẽ được Web Admin gọi qua: http://localhost:3000/api/auth/admin/...
router.get("/admin/users", adminController.getAllUsers);
router.get("/admin/notifications", adminController.getAllNotifications);

module.exports = router;