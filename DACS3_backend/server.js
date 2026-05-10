const express = require("express");
const cors = require("cors");
require("dotenv").config();

const { sequelize } = require("./src/models/index");
const authRoutes = require("./src/routes/auth.routes");
const courseRoutes = require("./src/routes/course.routes");
const lessonRoutes = require("./src/routes/lesson.routes");
const bookRoutes = require("./src/routes/book.routes");
const orderRoutes = require("./src/routes/order.routes");
const notificationRoutes = require("./src/routes/notification.routes");

const app = express();
const PORT = process.env.PORT || 3000;

app.use(
  cors({
    origin: "*",
    methods: ["GET", "POST", "PUT", "DELETE", "PATCH"],
    allowedHeaders: ["Content-Type", "Authorization"],
  }),
);
app.use(express.json());
app.use(express.urlencoded({ extended: true }));

// ─── Routes ──────────────────────────────────────────────
app.use("/api/auth", authRoutes);
app.use("/api/courses", courseRoutes);
app.use("/api/lessons", lessonRoutes);
app.use("/api/books", bookRoutes);
app.use("/api/orders", orderRoutes);
app.use("/api/notifications", notificationRoutes);

app.get("/api/health", (req, res) =>
  res.json({
    success: true,
    message: "DACS3 API đang chạy!",
    timestamp: new Date(),
  }),
);

app.use((req, res) =>
  res.status(404).json({
    success: false,
    message: `Route ${req.method} ${req.url} không tồn tại`,
  }),
);
app.use((err, req, res, next) =>
  res.status(500).json({ success: false, message: err.message }),
);

sequelize
  .authenticate()
  .then(() => {
    console.log("✅ Kết nối MySQL thành công");
    return sequelize.sync({ force: false });
  })
  .then(() => {
    app.listen(PORT, "0.0.0.0", () => {
      console.log(`🚀 Server tại http://localhost:${PORT}`);
      console.log(
        "📋 Routes: /api/auth | /api/courses | /api/lessons | /api/books | /api/orders",
      );
    });
  })
  .catch((err) => {
    console.error("❌ Lỗi:", err.message);
    process.exit(1);
  });
