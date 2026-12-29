Core Functional Requirements:
1. Expense Management: Add, update, view, and delete expenses with amount, category, date (using LocalDate), and description.
2. Category & Budget Limits: Use an Enum for categories (e.g., FOOD, TRANSPORT, UTILITIES, ENTERTAINMENT, OTHER). Allow users to set a monthly budget threshold per category and trigger console alerts when spending reaches 80% or exceeds 100% of the limit.
3. Filtering & Reporting: Filter expenses by category or date range, and display a summary report showing total spending and category-wise percentage breakdowns.
4. Input Validation & Error Handling: Validate user inputs cleanly (e.g., rejecting negative amounts or invalid dates) and handle errors using custom exceptions.

Technical & Structural Guidelines:
- No database connection is required; store data in-memory using Java Collections (ArrayList / HashMap).
- Organize your code using a clean layered package structure:
  com.elevorax.miniproject
    ├── Main.java (Entry point & console menu)
    ├── model (Expense POJO & Category Enum)
    ├── repository (In-memory data storage)
    ├── service (Business logic, budget checks, and validations)
    ├── exception (Custom domain exceptions)
    └── util (Input scanner & formatting helpers)
