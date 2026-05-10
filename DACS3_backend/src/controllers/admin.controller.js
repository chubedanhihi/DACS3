const { User, Notification } = require("../models");

// Lấy danh sách User cho Web Admin
exports.getAllUsers = async (req, res) => {
    try {
        const users = await User.findAll({
            // Chỉ lấy các cột cần thiết để bảo mật và nhẹ dữ liệu
            attributes: ['id', 'full_name', 'email', 'role', 'is_active', 'created_at'],
            order: [['created_at', 'DESC']]
        });
        res.json({ success: true, data: users });
    } catch (error) {
        res.status(500).json({ success: false, message: error.message });
    }
};

// Lấy danh sách Thông báo cho Web Admin
exports.getAllNotifications = async (req, res) => {
    try {
        const notis = await Notification.findAll({
            // QUAN TRỌNG: Include User để lấy tên người nhận hiển thị lên Web
            include: [{
                model: User,
                attributes: ['full_name', 'email']
            }],
            order: [['created_at', 'DESC']]
        });
        res.json({ success: true, data: notis });
    } catch (error) {
        res.status(500).json({ success: false, message: error.message });
    }
};