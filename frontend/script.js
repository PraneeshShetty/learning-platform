let allCourses = [
    { 
        title: "Java Programming", 
        description: "Learn Java from basics to advanced concepts",
        category: "Programming",
        rating: "4.8★",
        students: "12,340",
        duration: "12 weeks",
        level: "Beginner to Intermediate",
        about: "Master Java programming with comprehensive lessons covering OOP, data structures, and real-world applications. Perfect for beginners and intermediate developers.",
        contents: [
            "Java Fundamentals & Setup",
            "Object-Oriented Programming",
            "Data Structures & Collections",
            "Exception Handling",
            "File I/O Operations",
            "Building Real Projects",
            "Best Practices & Design Patterns"
        ],
        youtubeUrl: "https://www.youtube.com/results?search_query=java+programming+tutorial"
    },
    { 
        title: "Web Development", 
        description: "Master HTML, CSS, and JavaScript for web development",
        category: "Web",
        rating: "4.9★",
        students: "15,820",
        duration: "8 weeks",
        level: "Beginner",
        about: "Complete web development course covering frontend technologies. Learn to build beautiful, responsive websites using modern web standards.",
        contents: [
            "HTML5 Essentials",
            "CSS3 Styling & Layouts",
            "JavaScript Fundamentals",
            "DOM Manipulation",
            "Responsive Design",
            "Web APIs",
            "Portfolio Project"
        ],
        youtubeUrl: "https://www.youtube.com/results?search_query=web+development+tutorial"
    },
    { 
        title: "Python for Data Science", 
        description: "Learn Python programming with a focus on data science libraries",
        category: "Data",
        rating: "4.7★",
        students: "18,560",
        duration: "10 weeks",
        level: "Intermediate",
        about: "Dive into Python with focus on data science. Learn pandas, numpy, matplotlib, and scikit-learn to analyze and visualize data.",
        contents: [
            "Python Basics",
            "NumPy for Numerical Computing",
            "Pandas Data Analysis",
            "Data Visualization",
            "Statistical Analysis",
            "Machine Learning Basics",
            "Real-world Data Projects"
        ],
        youtubeUrl: "https://www.youtube.com/results?search_query=python+data+science+tutorial"
    },
    { 
        title: "Cloud Computing with AWS", 
        description: "Deploy and manage applications on Amazon Web Services",
        category: "Programming",
        rating: "4.8★",
        students: "8,920",
        duration: "9 weeks",
        level: "Intermediate to Advanced",
        about: "Learn AWS fundamentals and advanced deployment strategies. Get hands-on experience with EC2, S3, Lambda, and RDS services.",
        contents: [
            "AWS Fundamentals",
            "EC2 Instances",
            "S3 Storage",
            "Lambda Functions",
            "RDS Databases",
            "IAM & Security",
            "Deployment & Scaling"
        ],
        youtubeUrl: "https://www.youtube.com/results?search_query=AWS+cloud+computing+tutorial"
    },
    { 
        title: "Machine Learning Basics", 
        description: "Introduction to machine learning algorithms and applications",
        category: "Data",
        rating: "4.9★",
        students: "22,100",
        duration: "12 weeks",
        level: "Intermediate",
        about: "Get started with machine learning. Learn algorithms, model building, and real-world applications of AI and ML.",
        contents: [
            "ML Concepts & Algorithms",
            "Supervised Learning",
            "Unsupervised Learning",
            "Neural Networks",
            "Model Evaluation",
            "Feature Engineering",
            "Capstone Project"
        ],
        youtubeUrl: "https://www.youtube.com/results?search_query=machine+learning+tutorial"
    },
    { 
        title: "React.js Fundamentals", 
        description: "Build dynamic user interfaces with React and component-based architecture",
        category: "Web",
        rating: "4.9★",
        students: "19,450",
        duration: "7 weeks",
        level: "Intermediate",
        about: "Master React.js for building modern, scalable web applications. Learn hooks, state management, and component patterns.",
        contents: [
            "React Basics",
            "JSX & Components",
            "Props & State",
            "Hooks",
            "Context API",
            "Redux State Management",
            "Full Project Build"
        ],
        youtubeUrl: "https://www.youtube.com/results?search_query=React+javascript+tutorial"
    },
    { 
        title: "Database Design", 
        description: "Learn SQL and database design principles for scalable applications",
        category: "Data",
        rating: "4.8★",
        students: "10,230",
        duration: "6 weeks",
        level: "Intermediate",
        about: "Learn database design, SQL queries, and optimization techniques. Build efficient databases for real-world applications.",
        contents: [
            "Database Fundamentals",
            "SQL Queries",
            "Relational Design",
            "Indexing & Performance",
            "Transactions",
            "Normalization",
            "Real Database Projects"
        ],
        youtubeUrl: "https://www.youtube.com/results?search_query=SQL+database+tutorial"
    },
    { 
        title: "Mobile App Development", 
        description: "Create native and cross-platform mobile applications",
        category: "Programming",
        rating: "4.7★",
        students: "14,670",
        duration: "11 weeks",
        level: "Intermediate",
        about: "Develop mobile apps for iOS and Android. Learn React Native for cross-platform development.",
        contents: [
            "Mobile App Basics",
            "React Native Setup",
            "UI Components",
            "Navigation",
            "State Management",
            "APIs Integration",
            "App Store Deployment"
        ],
        youtubeUrl: "https://www.youtube.com/results?search_query=React+Native+mobile+app+tutorial"
    }
];

let currentFilter = 'all';

function loadCourses() {
    fetch("http://localhost:8080/courses")
      .then(res => res.json())
      .then(data => {
          if (data && data.length > 0) {
              allCourses = data.map((course, i) => ({
                  ...course,
                  category: ['Programming', 'Web', 'Data'][i % 3],
                  rating: (4.5 + Math.random() * 0.5).toFixed(1) + '★',
                  students: Math.floor(Math.random() * 25000).toLocaleString(),
                  duration: (Math.floor(Math.random() * 10) + 6) + ' weeks',
                  level: ['Beginner', 'Intermediate', 'Advanced'][i % 3],
                  about: course.description,
                  contents: ["Module 1", "Module 2", "Module 3", "Module 4", "Module 5", "Module 6", "Final Project"],
                  youtubeUrl: "https://www.youtube.com/results?search_query=" + encodeURIComponent(course.title)
              }));
          }
          displayCourses(allCourses);
          displayFeatured();
      })
      .catch(error => {
          console.log("Backend not available, using frontend courses");
          displayCourses(allCourses);
          displayFeatured();
      });
}

function displayFeatured() {
    const featured = allCourses.slice(0, 3);
    const featuredList = document.getElementById("featured-list");
    featuredList.innerHTML = "";
    
    featured.forEach(course => {
        featuredList.innerHTML += createCourseCard(course, true);
    });
}

function displayCourses(courses) {
    const courseList = document.getElementById("course-list");
    courseList.innerHTML = "";

    if (courses.length === 0) {
        courseList.innerHTML = "<p style='text-align:center; grid-column: 1/-1;'>No courses found.</p>";
        return;
    }

    courses.forEach(course => {
        courseList.innerHTML += createCourseCard(course, false);
    });
}

function createCourseCard(course, isFeatured) {
    const badge = isFeatured ? '<div style="position: absolute; top: 15px; right: 15px; background: #fbbf24; color: #000; padding: 5px 12px; border-radius: 20px; font-size: 12px; font-weight: bold;">⭐ Featured</div>' : '';
    
    return `
        <div class="course-card" style="position: relative; cursor: pointer;" onclick="openCourseDetail('${course.title}')">
            ${badge}
            <h3>${course.title}</h3>
            <p>${course.description}</p>
            <div class="rating">${course.rating} • ${course.students || 'N/A'} students</div>
            <button onclick="event.stopPropagation(); enroll('${course.title}')">Enroll Now</button>
        </div>
    `;
}

function openCourseDetail(courseTitle) {
    const course = allCourses.find(c => c.title === courseTitle);
    if (!course) return;

    document.getElementById('modalTitle').textContent = course.title;
    document.getElementById('modalRating').textContent = `${course.rating} • ${course.students} students enrolled`;
    document.getElementById('modalDescription').textContent = course.about;
    
    const contentsList = document.getElementById('modalContents');
    contentsList.innerHTML = course.contents.map(content => `<li>${content}</li>`).join('');
    
    document.getElementById('modalStudents').textContent = course.students;
    document.getElementById('modalDuration').textContent = course.duration;
    document.getElementById('modalLevel').textContent = course.level;
    
    const youtubeLink = document.getElementById('youtubeLink');
    youtubeLink.href = course.youtubeUrl;
    
    const enrollBtn = document.getElementById('enrollBtn');
    enrollBtn.onclick = () => {
        enroll(course.title);
        closeCourseDetail();
    };

    document.getElementById('courseModal').style.display = 'block';
}

function closeCourseDetail() {
    document.getElementById('courseModal').style.display = 'none';
}

function enroll(title) {
    let myCourses = JSON.parse(localStorage.getItem("myCourses")) || [];
    if (!myCourses.includes(title)) {
        myCourses.push(title);
        localStorage.setItem("myCourses", JSON.stringify(myCourses));
        alert("🎉 Successfully enrolled in " + title);
    } else {
        alert("You are already enrolled in " + title);
    }
}

// Close modal when clicking X
document.addEventListener("DOMContentLoaded", () => {
    loadCourses();
    
    const closeBtn = document.querySelector('.close');
    if (closeBtn) {
        closeBtn.onclick = closeCourseDetail;
    }
    
    // Close modal when clicking outside
    window.onclick = function(event) {
        const modal = document.getElementById('courseModal');
        if (event.target === modal) {
            closeCourseDetail();
        }
    };
    
    const searchBox = document.getElementById("search");
    if (searchBox) {
        searchBox.addEventListener("input", (e) => {
            const searchTerm = e.target.value.toLowerCase();
            const filtered = allCourses.filter(course => 
                course.title.toLowerCase().includes(searchTerm) || 
                course.description.toLowerCase().includes(searchTerm)
            );
            displayCourses(filtered);
        });
    }
    
    // Filter buttons
    const filterBtns = document.querySelectorAll(".filter-btn");
    filterBtns.forEach(btn => {
        btn.addEventListener("click", () => {
            filterBtns.forEach(b => b.classList.remove("active"));
            btn.classList.add("active");
            
            const filter = btn.dataset.filter;
            currentFilter = filter;
            
            if (filter === 'all') {
                displayCourses(allCourses);
            } else {
                const filtered = allCourses.filter(c => c.category.includes(filter));
                displayCourses(filtered);
            }
        });
    });
});