# 🚀 Quick Start Guide - Online Learning Platform

## 📌 System Overview

Your Online Learning Platform now has a complete **authentication and role-based access control system** with three user types:
- **Students** - Enroll and access courses
- **Course Providers** - Submit courses for approval
- **Admins** - Approve/reject courses and manage the platform

---

## ⚡ Quick Setup (5 minutes)

### 1️⃣ **Start Backend**
```bash
cd online-learning-backend
mvn spring-boot:run
```
The server runs on `http://localhost:8080`

### 2️⃣ **Open Frontend**
Open `frontend/index.html` in your browser OR serve it:
```bash
cd frontend
python -m http.server 5500
# Then visit http://localhost:5500
```

### 3️⃣ **Ensure MongoDB is Running**
```bash
mongod
```

---

## 👥 Test Accounts

### Default Admin (Auto-created)
```
Email:    admin@onlinelearning.com
Password: admin123
Role:     ADMIN
```

### Create Your Own
1. Go to `login.html`
2. Click "Sign Up"
3. Choose your role (Student, Provider, or Admin)
4. Create account

---

## 🎯 Test Each Role

### 🧑‍🎓 **As a Student**

**Sign Up:**
- Go to login.html → Sign Up
- Select role: "Student (Learner)"
- Create account

**Browse Courses:**
- Open index.html
- See all available courses
- Click on any course to view details

**Enroll:**
- Click "Enroll in Course"
- Course appears in "My Courses"

**View Enrolled Courses:**
- Go to mycourses.html
- See all enrolled courses
- Click "Unenroll" to drop a course

---

### 🏫 **As a Course Provider**

**Sign Up:**
- Go to login.html → Sign Up
- Select role: "Course Provider"
- Enter your organization name
- Create account

**Submit Course:**
1. Login successfully (redirects to Provider Dashboard)
2. Click "Create Course Request" in sidebar
3. Fill in course title and description
4. Click "Submit for Approval"

**Track Approval:**
1. Go to "Your Course Requests" section
2. Status shows: PENDING → APPROVED/REJECTED
3. View rejection reason if denied

**View Published Courses:**
1. Go to "My Published Courses"
2. See courses that were approved
3. Monitor student enrollments

---

### 👨‍💼 **As an Admin**

**Login:**
- Email: `admin@onlinelearning.com`
- Password: `admin123`
- Redirects to Admin Dashboard

**Approve Courses:**
1. Click "Approve Courses" in sidebar
2. See pending course requests
3. Click "Approve" button
4. Course goes live immediately

**Reject Courses:**
1. Click "Reject" button on pending course
2. Enter rejection reason in text field
3. Provider sees feedback

**View Statistics:**
- Dashboard shows:
  - Total users
  - Total courses
  - Pending approvals
  - Approved courses

**Manage All Courses:**
- Click "All Courses" to see entire catalog
- View provider names and student counts

---

## 🔐 Key Features

### Authentication
✅ Secure login/signup with SHA-256 password hashing
✅ JWT tokens for session management
✅ Role-based access control
✅ Auto-logout on token expiry

### Course Management
✅ Providers submit courses for approval
✅ Admins review and approve/reject
✅ Students browse and enroll
✅ Track student enrollments per course

### Dashboard Features
✅ Student: View enrolled courses
✅ Provider: Track course requests and approvals
✅ Admin: Approve courses and view statistics

---

## 📱 Page Navigation

### Public Pages
- **index.html** - Course catalog (requires login to enroll)
- **login.html** - Login/Signup

### Protected Pages (Login Required)
- **mycourses.html** - Student's enrolled courses
- **provider-dashboard.html** - For Course Providers
- **admin-dashboard.html** - For Admins

---

## 🐛 Troubleshooting

### "Cannot connect to API"
```
✓ Check if backend is running: http://localhost:8080
✓ Verify MongoDB is running
✓ Check browser console for errors (F12)
```

### "Login not working"
```
✓ Verify email format
✓ Check password is correct
✓ Make sure user exists in database
✓ Try signup instead
```

### "Can't see courses"
```
✓ Backend might not have initialized data
✓ Restart backend with: mvn spring-boot:run
✓ Check MongoDB has "courses" collection
```

### "Provider dashboard not loading"
```
✓ Ensure you logged in as PROVIDER
✓ Check localStorage has authToken
✓ Open browser console (F12) to see errors
```

---

## 🔄 Complete User Flow Example

### Scenario: Publish a Course

**Step 1: Admin Account Setup** (One-time)
- Login with `admin@onlinelearning.com` / `admin123`
- Verify admin dashboard loads

**Step 2: Provider Registration**
- Logout from admin
- Go to login.html
- Sign up as "Course Provider"
- Enter: Email, Name, Organization

**Step 3: Submit Course**
- Redirects to Provider Dashboard
- Click "Create Course Request"
- Enter: "Python Basics" | "Learn Python fundamentals"
- Click "Submit for Approval"
- See status: PENDING

**Step 4: Admin Approval**
- Login as admin again
- Go to "Approve Courses"
- See provider's request
- Click "Approve"

**Step 5: Student Enrollment**
- Logout from admin
- Sign up as "Student"
- Go to index.html
- See "Python Basics" course
- Click "Enroll in Course"
- Check "My Courses" to verify

---

## 📊 API Endpoints Reference

### Auth Endpoints
```
POST   /auth/signup      → Register user
POST   /auth/login       → Login user
GET    /auth/profile/{userId}   → Get user info
PUT    /auth/profile/{userId}   → Update profile
```

### Course Endpoints
```
GET    /courses          → List all courses
POST   /courses/{id}/enroll     → Enroll student
DELETE /courses/{id}/unenroll   → Unenroll student
GET    /courses/student/{id}    → Get student's courses
```

### Course Request Endpoints (Admin/Provider)
```
POST   /courses/request/submit         → Submit for approval
GET    /courses/request/pending        → Get pending (admin)
GET    /courses/request/provider/{id}  → Get provider's requests
PUT    /courses/request/{id}/approve   → Approve (admin)
PUT    /courses/request/{id}/reject    → Reject (admin)
```

---

## 💡 Pro Tips

1. **Clear Cache**: If stuck, clear localStorage:
   - Open Console (F12)
   - Type: `localStorage.clear()`
   - Refresh page

2. **Create Multiple Accounts**: Test all roles independently

3. **Monitor Console**: Open F12 for error details

4. **Database Check**: View MongoDB collections:
   ```bash
   mongosh
   use learningdb
   db.users.find()
   db.courses.find()
   db.course_requests.find()
   ```

5. **Token Info**: Your JWT token is in localStorage:
   - Open DevTools → Application → localStorage
   - View `authToken` value

---

## 📖 Full Documentation

See **AUTHENTICATION_FEATURES.md** for detailed documentation on:
- Complete API reference
- Database schema
- Security features
- Architecture details
- Future enhancements

---

## ✅ Verification Checklist

After setup, verify:

- [ ] Backend starts without errors
- [ ] MongoDB connection successful
- [ ] Frontend loads at http://localhost:5500 (or file://)
- [ ] Can signup as STUDENT
- [ ] Can signup as PROVIDER
- [ ] Can login with admin account
- [ ] Can enroll in a course
- [ ] Can submit course request as provider
- [ ] Can approve course as admin
- [ ] Can view statistics on admin dashboard

---

**You're all set! Happy learning! 🎓**

For questions or issues, check the full documentation in AUTHENTICATION_FEATURES.md
