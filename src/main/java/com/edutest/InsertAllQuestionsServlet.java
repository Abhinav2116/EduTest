package com.edutest;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/InsertAllQuestionsServlet")
public class InsertAllQuestionsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            Connection conn = DatabaseConnection.initializeDatabase();
            String sql = "INSERT INTO questions (que, opt_a, opt_b, opt_c, opt_d, ans_opt, category) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            // ---------------- AIML Questions (20) ----------------
            String[][] aimlQuestions = {
                {"What does AI stand for?", "Artificial Information", "Artificial Intelligence", "Automated Interface", "Applied Informatics", "B"},
                {"Which algorithm is commonly used in ML?", "Linear Regression", "Binary Search", "Merge Sort", "DFS", "A"},
                {"Which AI technique is used for image recognition?", "Supervised Learning", "Reinforcement Learning", "Unsupervised Learning", "Genetic Algorithm", "A"},
                {"Which learning type uses labeled data?", "Supervised", "Unsupervised", "Reinforcement", "Self-Learning", "A"},
                {"Which learning type uses rewards?", "Supervised", "Unsupervised", "Reinforcement", "Deep Learning", "C"},
                {"Which AI technique is used for clustering?", "Supervised Learning", "Unsupervised Learning", "Reinforcement", "Expert Systems", "B"},
                {"Which algorithm is used for decision-making in AI?", "Decision Tree", "Bubble Sort", "DFS", "Linear Search", "A"},
                {"NLP stands for?", "Natural Learning Process", "Neural Language Processing", "Natural Language Processing", "None", "C"},
                {"Which is a type of ML?", "Supervised", "Unsupervised", "Reinforcement", "All of the above", "D"},
                {"Which is a type of AI?", "Weak AI", "Strong AI", "General AI", "All of the above", "D"},
                {"Which is a neural network type?", "CNN", "RNN", "ANN", "All of the above", "D"},
                {"Which AI application is used in autonomous cars?", "Computer Vision", "Robotics", "Expert System", "All of the above", "D"},
                {"Which AI subfield deals with reasoning?", "Machine Learning", "Knowledge Representation", "Computer Vision", "Robotics", "B"},
                {"Which is an AI programming language?", "Python", "Lisp", "Java", "All of the above", "D"},
                {"Which AI approach is trial and error based?", "Heuristic", "Genetic Algorithm", "Reinforcement Learning", "Rule-Based", "C"},
                {"Which AI is used in chatbots?", "Rule-Based AI", "ML-Based AI", "NLP", "All of the above", "D"},
                {"Which AI method imitates human brain?", "ANN", "Decision Tree", "Random Forest", "SVM", "A"},
                {"Which AI task is classification?", "Supervised Learning", "Unsupervised Learning", "Reinforcement Learning", "All", "A"},
                {"Which AI technique is used for predicting trends?", "Regression", "Clustering", "Classification", "Optimization", "A"},
                {"Which is not AI?", "Machine Learning", "Blockchain", "Expert System", "Neural Network", "B"}
            };

            for (String[] q : aimlQuestions) {
                ps.setString(1, q[0]);
                ps.setString(2, q[1]);
                ps.setString(3, q[2]);
                ps.setString(4, q[3]);
                ps.setString(5, q[4]);
                ps.setString(6, q[5]);
                ps.setString(7, "AIML");
                ps.addBatch();
            }

            // ---------------- DS Questions (20) ----------------
            String[][] dsQuestions = {
                {"Which data structure uses LIFO?", "Queue", "Stack", "Linked List", "Tree", "B"},
                {"Which data structure uses FIFO?", "Queue", "Stack", "Graph", "Hash Table", "A"},
                {"Which is a linear DS?", "Array", "Graph", "Tree", "Heap", "A"},
                {"Which is a non-linear DS?", "Array", "Stack", "Tree", "Queue", "C"},
                {"Which DS is used in recursion?", "Queue", "Stack", "Array", "Tree", "B"},
                {"Which DS is used in BFS?", "Stack", "Queue", "Heap", "Graph", "B"},
                {"Which DS is used in DFS?", "Stack", "Queue", "Heap", "Graph", "A"},
                {"Which DS allows fast search?", "Array", "Linked List", "Hash Table", "Stack", "C"},
                {"Which DS uses key-value?", "Array", "Hash Table", "Queue", "Stack", "B"},
                {"Which DS is used in priority scheduling?", "Queue", "Stack", "Heap", "Tree", "C"},
                {"Which DS is best for adjacency representation?", "Array", "Linked List", "Graph", "Stack", "C"},
                {"Which DS uses nodes and pointers?", "Array", "Stack", "Linked List", "Queue", "C"},
                {"Which is doubly linked?", "Singly LL", "Queue", "DLL", "Stack", "C"},
                {"Which DS uses circular arrangement?", "Circular Queue", "Stack", "Array", "Graph", "A"},
                {"Which DS supports push and pop?", "Queue", "Stack", "Linked List", "Tree", "B"},
                {"Which DS is used in undo operation?", "Stack", "Queue", "Heap", "Tree", "A"},
                {"Which DS is used for expression evaluation?", "Stack", "Queue", "Array", "Graph", "A"},
                {"Which DS is used for BFS of graph?", "Queue", "Stack", "Heap", "Tree", "A"},
                {"Which DS stores hierarchy?", "Array", "Stack", "Tree", "Queue", "C"},
                {"Which DS is used in memory allocation?", "Heap", "Stack", "Queue", "Array", "A"}
            };

            for (String[] q : dsQuestions) {
                ps.setString(1, q[0]);
                ps.setString(2, q[1]);
                ps.setString(3, q[2]);
                ps.setString(4, q[3]);
                ps.setString(5, q[4]);
                ps.setString(6, q[5]);
                ps.setString(7, "DS");
                ps.addBatch();
            }

            // ---------------- DBMS Questions (20) ----------------
            String[][] dbmsQuestions = {
                {"What does DBMS stand for?", "Database Management System", "Data Backup Management System", "Digital Binary Management System", "Database Binary Management System", "A"},
                {"Which is a type of DBMS?", "Hierarchical", "Network", "Relational", "All of the above", "D"},
                {"Which SQL command is used to remove data?", "DELETE", "DROP", "TRUNCATE", "REMOVE", "A"},
                {"Which command modifies data?", "INSERT", "UPDATE", "ALTER", "DELETE", "B"},
                {"Primary key is?", "Unique", "Nullable", "Duplicate allowed", "Optional", "A"},
                {"Foreign key is?", "Unique", "References primary key", "Duplicate allowed", "Optional", "B"},
                {"Normalization removes?", "Data redundancy", "Data integrity", "Data access", "None", "A"},
                {"Which is not a normal form?", "1NF", "2NF", "5NF", "6NF", "D"},
                {"DBMS stores?", "Data", "Programs", "OS", "Both data and programs", "D"},
                {"Which DBMS uses tables?", "Hierarchical", "Network", "Relational", "Object-Oriented", "C"},
                {"Which is a DBMS software?", "MySQL", "Windows", "Linux", "Excel", "A"},
                {"Which operation is retrieval?", "SELECT", "INSERT", "UPDATE", "DELETE", "A"},
                {"Transaction ensures?", "Atomicity", "Consistency", "Isolation", "All of the above", "D"},
                {"Which is a DDL command?", "CREATE", "INSERT", "UPDATE", "DELETE", "A"},
                {"Which is DML command?", "UPDATE", "CREATE", "DROP", "ALTER", "A"},
                {"Which is a DBMS architecture?", "1-Tier", "2-Tier", "3-Tier", "All of the above", "D"},
                {"Which DBMS stores large data efficiently?", "File System", "DBMS", "Spreadsheet", "None", "B"},
                {"Index improves?", "Insertion", "Deletion", "Search", "Update", "C"},
                {"Which SQL clause filters rows?", "WHERE", "GROUP BY", "ORDER BY", "HAVING", "A"},
                {"Which DBMS property ensures correctness?", "ACID", "BASE", "CRUD", "None", "A"}
            };

            for (String[] q : dbmsQuestions) {
                ps.setString(1, q[0]);
                ps.setString(2, q[1]);
                ps.setString(3, q[2]);
                ps.setString(4, q[3]);
                ps.setString(5, q[4]);
                ps.setString(6, q[5]);
                ps.setString(7, "DBMS");
                ps.addBatch();
            }

            // ---------------- OS Questions (20) ----------------
            String[][] osQuestions = {
                {"Which OS is used in smartphones commonly?", "Windows", "Linux", "Android", "Unix", "C"},
                {"Which is not an OS?", "Linux", "Windows", "Oracle", "Unix", "C"},
                {"Which OS is open source?", "Windows", "Linux", "MacOS", "iOS", "B"},
                {"Which OS uses GUI?", "DOS", "Linux", "Windows", "Unix", "C"},
                {"Which OS uses shell?", "Windows", "DOS", "Linux", "All", "C"},
                {"OS manages?", "Hardware", "Software", "Both", "None", "C"},
                {"Which scheduling is preemptive?", "FCFS", "SJF", "Round Robin", "All", "C"},
                {"Which is non-preemptive?", "FCFS", "Round Robin", "SJF Preemptive", "All", "A"},
                {"Which memory allocation is used by OS?", "Contiguous", "Paging", "Segmentation", "All", "D"},
                {"Which OS supports multitasking?", "DOS", "Windows", "All", "Unix", "C"},
                {"Which OS supports multiprocessing?", "Windows", "Linux", "Unix", "All", "D"},
                {"Which OS is real-time?", "RTOS", "Windows", "Linux", "Unix", "A"},
                {"Which OS is distributed?", "Windows", "Linux", "Distributed OS", "Unix", "C"},
                {"Which OS uses kernel?", "Windows", "Linux", "Unix", "All", "D"},
                {"Which is a type of OS?", "Batch", "Time-Sharing", "Network", "All", "D"},
                {"Which OS uses virtual memory?", "Windows", "Linux", "Unix", "All", "D"},
                {"Which OS supports threads?", "Windows", "Linux", "Unix", "All", "D"},
                {"Which OS manages processes?", "Windows", "Linux", "Unix", "All", "D"},
                {"Which OS manages file system?", "Windows", "Linux", "Unix", "All", "D"},
                {"Which OS ensures security?", "Windows", "Linux", "Unix", "All", "D"}
            };

            for (String[] q : osQuestions) {
                ps.setString(1, q[0]);
                ps.setString(2, q[1]);
                ps.setString(3, q[2]);
                ps.setString(4, q[3]);
                ps.setString(5, q[4]);
                ps.setString(6, q[5]);
                ps.setString(7, "OS");
                ps.addBatch();
            }

            // ---------------- C++ Questions (20) ----------------
            String[][] cppQuestions = {
                {"Which operator is used for scope resolution in C++?", "::", "->", ".*", "&&", "A"},
                {"Which feature is not supported by C++?", "OOPs", "Pointers", "Multithreading", "Inheritance", "C"},
                {"Which is correct syntax for main?", "int main()", "void main()", "main()", "All", "A"},
                {"C++ supports?", "Procedural", "OOPs", "Both", "None", "C"},
                {"Which is used for dynamic memory?", "malloc", "new", "alloc", "create", "B"},
                {"Which is not C++ access specifier?", "public", "private", "protected", "package", "D"},
                {"Which keyword prevents inheritance?", "final", "sealed", "private", "none", "B"},
                {"Which operator is for pointer dereference?", "*", "&", "->", ".", "A"},
                {"Which STL container is dynamic array?", "vector", "list", "map", "set", "A"},
                {"Which STL container is key-value?", "vector", "map", "list", "set", "B"},
                {"Which is not a loop?", "for", "while", "repeat", "do-while", "C"},
                {"Which operator is bitwise AND?", "&", "|", "^", "~", "A"},
                {"Which operator is bitwise OR?", "|", "&", "^", "~", "A"},
                {"Which operator is bitwise XOR?", "^", "&", "|", "~", "A"},
                {"Which is correct for class inheritance?", "class A:B{}", "class A->B{}", "class A<B{}", "class A:B[]{}", "A"},
                {"Which is correct for constructor?", "void constructor()", "ClassName()", "int ClassName()", "All", "B"},
                {"Which keyword is used for polymorphism?", "virtual", "override", "friend", "all", "A"},
                {"Which function cannot be inherited?", "private", "public", "protected", "all", "A"},
                {"Which operator allocates memory?", "malloc", "new", "create", "alloc", "B"},
                {"Which operator deallocates memory?", "delete", "free", "del", "remove", "A"}
            };

            for (String[] q : cppQuestions) {
                ps.setString(1, q[0]);
                ps.setString(2, q[1]);
                ps.setString(3, q[2]);
                ps.setString(4, q[3]);
                ps.setString(5, q[4]);
                ps.setString(6, q[5]);
                ps.setString(7, "CPP");   // instead of "C++"
                ps.addBatch();
            }

            // Execute all batch inserts
            ps.executeBatch();

            ps.close();
            conn.close();

            response.getWriter().println("All 100 questions inserted successfully!");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error inserting questions: " + e.getMessage());
        }
    }
}
