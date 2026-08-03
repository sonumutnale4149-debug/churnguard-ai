# ChurnGuard AI Database Design

---

## 1. Users

### Purpose

Stores all authenticated users who can access the ChurnGuard AI system.

Examples:
- Admin
- Business Manager
- Analyst

---

### Columns

| Column Name | Data Type | Constraints | Description |
|-------------|-----------|-------------|-------------|
| id | BIGSERIAL | PRIMARY KEY | Unique user identifier |
| first_name | VARCHAR(50) | NOT NULL | User's first name |
| last_name | VARCHAR(50) | NOT NULL | User's last name |
| email | VARCHAR(100) | UNIQUE, NOT NULL | User login email |
| password | VARCHAR(255) | NOT NULL | Encrypted password (BCrypt) |
| phone_number | VARCHAR(15) | NULL | Contact number |
| account_status | VARCHAR(20) | NOT NULL | ACTIVE / INACTIVE |
| last_login | TIMESTAMP | NULL | Last successful login |
| created_at | TIMESTAMP | NOT NULL | Record creation timestamp |
| updated_at | TIMESTAMP | NOT NULL | Last modified timestamp |

---

### Primary Key

- id

---

### Unique Constraint

- email

---

### Relationships

- One User can have one or more Roles.
- Relationship handled through the `user_roles` table.

---

### Notes

- Passwords are stored using BCrypt hashing.
- Email must be unique.
- Every user must have at least one role.
- `created_at` and `updated_at` are maintained automatically.

---

## 2. Roles

### Purpose

Stores all roles available in the ChurnGuard AI system.

Roles define what a user is allowed to access within the application.

Examples:
- ADMIN
- BUSINESS_MANAGER
- ANALYST

---

### Columns

| Column Name | Data Type | Constraints | Description |
|-------------|-----------|-------------|-------------|
| id | BIGSERIAL | PRIMARY KEY | Unique role identifier |
| role_name | VARCHAR(50) | UNIQUE, NOT NULL | Name of the role |
| role_description | VARCHAR(255) | NOT NULL | Description of the role |
| created_at | TIMESTAMP | NOT NULL | Record creation timestamp |
| updated_at | TIMESTAMP | NOT NULL | Last modified timestamp |

---

### Primary Key

- id

---

### Unique Constraint

- role_name

---

### Relationships

- One Role can be assigned to many Users.
- Relationship handled through the `user_roles` table.

---

### Default Roles

- ADMIN
- BUSINESS_MANAGER
- ANALYST

---

### Notes

- Role names must be unique.
- Role names should always be stored in uppercase.

---

## 3. User Roles

### Purpose

Maps users to their assigned roles.

This table enables Role-Based Access Control (RBAC) by allowing one user to have one or more roles.

---

### Columns

| Column Name | Data Type | Constraints | Description |
|-------------|-----------|-------------|-------------|
| id | BIGSERIAL | PRIMARY KEY | Unique mapping identifier |
| user_id | BIGINT | NOT NULL, FOREIGN KEY | References users.id |
| role_id | BIGINT | NOT NULL, FOREIGN KEY | References roles.id |
| created_at | TIMESTAMP | NOT NULL | Record creation timestamp |

---

### Primary Key

- id

---

### Foreign Keys

- user_id → users(id)
- role_id → roles(id)

---

### Relationships

- Many User Roles belong to one User.
- Many User Roles belong to one Role.

---

### Notes

- A user can have multiple roles.
- A role can be assigned to multiple users.
- Duplicate user-role combinations should not be allowed.

---

### Unique Constraint

- (user_id, role_id)

---

## 4. Customers

### Purpose

Stores customer information for subscribers whose behaviour will be monitored to predict churn.

Every customer can have one or more subscriptions, multiple activities, churn predictions, and retention actions.

---

### Columns

| Column Name | Data Type | Constraints | Description |
|-------------|-----------|-------------|-------------|
| id | BIGSERIAL | PRIMARY KEY | Unique customer identifier |
| customer_code | VARCHAR(20) | UNIQUE, NOT NULL | Business customer ID (e.g., CUST000001) |
| first_name | VARCHAR(50) | NOT NULL | Customer first name |
| last_name | VARCHAR(50) | NOT NULL | Customer last name |
| email | VARCHAR(100) | UNIQUE, NOT NULL | Customer email address |
| phone_number | VARCHAR(15) | NULL | Contact number |
| date_of_birth | DATE | NULL | Customer birth date |
| gender | VARCHAR(20) | NULL | Male, Female, Other |
| address | VARCHAR(255) | NULL | Customer address |
| city | VARCHAR(100) | NULL | Customer city |
| state | VARCHAR(100) | NULL | Customer state |
| country | VARCHAR(100) | NULL | Customer country |
| postal_code | VARCHAR(20) | NULL | ZIP / Postal code |
| customer_status | VARCHAR(20) | NOT NULL | ACTIVE / INACTIVE |
| registration_date | DATE | NOT NULL | Customer registration date |
| created_at | TIMESTAMP | NOT NULL | Record creation timestamp |
| updated_at | TIMESTAMP | NOT NULL | Last modified timestamp |

---

### Primary Key

- id

---

### Unique Constraints

- customer_code
- email

---

### Relationships

- One Customer can have multiple Subscriptions.
- One Customer can have multiple Customer Activities.
- One Customer can have multiple Churn Predictions.
- One Customer can have multiple Retention Actions.
- One Customer can receive multiple Notifications.

---

### Notes

- `customer_code` will be generated automatically.
- Customer email must be unique.
- Customer status indicates whether the customer is currently active in the system.
- Customer records are never physically deleted; instead, the status is changed to `INACTIVE`.

---

## 5. Subscriptions

### Purpose

Stores subscription details for each customer.

A customer can have one or more subscriptions throughout their lifecycle. This table tracks subscription status, plan details, billing information, and renewal dates.

---

### Columns

| Column Name | Data Type | Constraints | Description |
|-------------|-----------|-------------|-------------|
| id | BIGSERIAL | PRIMARY KEY | Unique subscription identifier |
| customer_id | BIGINT | NOT NULL, FOREIGN KEY | References customers.id |
| subscription_code | VARCHAR(20) | UNIQUE, NOT NULL | Business subscription ID |
| plan_name | VARCHAR(100) | NOT NULL | Subscription plan name |
| plan_type | VARCHAR(50) | NOT NULL | MONTHLY / QUARTERLY / YEARLY |
| subscription_status | VARCHAR(20) | NOT NULL | ACTIVE / EXPIRED / CANCELLED |
| start_date | DATE | NOT NULL | Subscription start date |
| end_date | DATE | NOT NULL | Subscription end date |
| monthly_fee | DECIMAL(10,2) | NOT NULL | Monthly subscription fee |
| auto_renew | BOOLEAN | NOT NULL | Auto-renew enabled or not |
| cancellation_date | DATE | NULL | Date of cancellation |
| cancellation_reason | VARCHAR(255) | NULL | Reason provided by customer |
| created_at | TIMESTAMP | NOT NULL | Record creation timestamp |
| updated_at | TIMESTAMP | NOT NULL | Last modified timestamp |

---

### Primary Key

- id

---

### Foreign Key

- customer_id → customers(id)

---

### Unique Constraint

- subscription_code

---

### Relationships

- One Customer can have many Subscriptions.
- One Subscription belongs to exactly one Customer.

---

### Notes

- `subscription_code` will be generated automatically.
- Cancellation fields remain NULL until a subscription is cancelled.
- Historical subscriptions are retained for reporting and churn analysis.
- Subscription records are never permanently deleted.

---

## 6. Customer Activities

### Purpose

Stores customer behaviour and engagement data.

This is the primary source of information for the AI churn prediction model. Customer activities help identify behavioural patterns that indicate whether a customer is likely to churn.

---

### Columns

| Column Name | Data Type | Constraints | Description |
|-------------|-----------|-------------|-------------|
| id | BIGSERIAL | PRIMARY KEY | Unique activity identifier |
| customer_id | BIGINT | NOT NULL, FOREIGN KEY | References customers.id |
| activity_type | VARCHAR(50) | NOT NULL | LOGIN, PAYMENT, SUPPORT_TICKET, PLAN_CHANGE, etc. |
| activity_date | TIMESTAMP | NOT NULL | Date and time of the activity |
| activity_description | VARCHAR(255) | NULL | Additional activity details |
| login_count | INT | DEFAULT 0 | Number of logins |
| session_duration | INT | NULL | Session duration in minutes |
| payment_status | VARCHAR(20) | NULL | SUCCESS / FAILED / PENDING |
| support_ticket_count | INT | DEFAULT 0 | Number of support tickets |
| plan_changed | BOOLEAN | DEFAULT FALSE | Whether the customer changed plans |
| device_type | VARCHAR(50) | NULL | Mobile, Desktop, Tablet |
| created_at | TIMESTAMP | NOT NULL | Record creation timestamp |

---

### Primary Key

- id

---

### Foreign Key

- customer_id → customers(id)

---

### Relationships

- Many Customer Activities belong to one Customer.

---

### Activity Types

- LOGIN
- PAYMENT
- SUPPORT_TICKET
- PLAN_CHANGE
- PROFILE_UPDATE
- PASSWORD_RESET

---

### Notes

- Multiple activity records can exist for the same customer.
- These records will be used to generate behavioural features for AI prediction.
- Activities should never be deleted because they are valuable for analytics and machine learning.

---

## 7. Churn Predictions

### Purpose

Stores the predictions generated by the AI model.

Each prediction represents the churn analysis for a customer at a specific point in time. This enables historical tracking, model evaluation, and comparison of predictions over time.

---

### Columns

| Column Name | Data Type | Constraints | Description |
|-------------|-----------|-------------|-------------|
| id | BIGSERIAL | PRIMARY KEY | Unique prediction identifier |
| customer_id | BIGINT | NOT NULL, FOREIGN KEY | References customers.id |
| prediction_date | TIMESTAMP | NOT NULL | Date and time of prediction |
| churn_probability | DECIMAL(5,2) | NOT NULL | Probability of churn (0–100%) |
| risk_level | VARCHAR(20) | NOT NULL | LOW / MEDIUM / HIGH |
| predicted_result | VARCHAR(20) | NOT NULL | LIKELY_TO_CHURN / NOT_LIKELY_TO_CHURN |
| confidence_score | DECIMAL(5,2) | NOT NULL | AI model confidence (0–100%) |
| model_version | VARCHAR(20) | NOT NULL | Version of the AI model |
| prediction_reason | VARCHAR(255) | NULL | Short explanation for the prediction |
| created_at | TIMESTAMP | NOT NULL | Record creation timestamp |

---

### Primary Key

- id

---

### Foreign Key

- customer_id → customers(id)

---

### Relationships

- One Customer can have many Churn Predictions.
- Each prediction belongs to one Customer.

---

### Risk Levels

- LOW
- MEDIUM
- HIGH

---

### Prediction Results

- LIKELY_TO_CHURN
- NOT_LIKELY_TO_CHURN

---

### Notes

- Predictions are never updated or deleted.
- Every prediction is stored as historical data.
- Historical predictions help evaluate and improve future AI models.
- The latest prediction will be shown on the dashboard, while previous predictions remain available for analysis.

---

## 8. Retention Actions

### Purpose

Stores the retention strategies recommended or applied to customers who are identified as being at risk of churn.

This table helps track whether retention efforts were successful.

---

### Columns

| Column Name | Data Type | Constraints | Description |
|-------------|-----------|-------------|-------------|
| id | BIGSERIAL | PRIMARY KEY | Unique retention action identifier |
| customer_id | BIGINT | NOT NULL, FOREIGN KEY | References customers.id |
| prediction_id | BIGINT | NOT NULL, FOREIGN KEY | References churn_predictions.id |
| action_type | VARCHAR(50) | NOT NULL | Type of retention action |
| action_description | VARCHAR(255) | NOT NULL | Details of the retention action |
| action_status | VARCHAR(20) | NOT NULL | PENDING / COMPLETED / FAILED |
| action_date | TIMESTAMP | NOT NULL | Date and time the action was performed |
| performed_by | BIGINT | NOT NULL, FOREIGN KEY | References users.id |
| customer_response | VARCHAR(20) | NULL | ACCEPTED / REJECTED / NO_RESPONSE |
| remarks | VARCHAR(255) | NULL | Additional notes |
| created_at | TIMESTAMP | NOT NULL | Record creation timestamp |

---

### Primary Key

- id

---

### Foreign Keys

- customer_id → customers(id)
- prediction_id → churn_predictions(id)
- performed_by → users(id)

---

### Relationships

- One Customer can have multiple Retention Actions.
- One Churn Prediction can lead to multiple Retention Actions.
- One User can perform multiple Retention Actions.

---

### Action Types

- DISCOUNT_OFFER
- PLAN_UPGRADE
- FREE_TRIAL_EXTENSION
- PERSONAL_CALL
- EMAIL_CAMPAIGN
- LOYALTY_REWARD

---

### Action Status

- PENDING
- COMPLETED
- FAILED

---

### Customer Response

- ACCEPTED
- REJECTED
- NO_RESPONSE

---

### Notes

- Every retention action is linked to the prediction that triggered it.
- Historical retention actions are never deleted.
- This table helps measure which retention strategies are most effective.

---

## 9. Notifications

### Purpose

Stores system notifications related to churn predictions and retention activities.

Notifications help users respond quickly to high-risk customers and other important events.

---

### Columns

| Column Name | Data Type | Constraints | Description |
|-------------|-----------|-------------|-------------|
| id | BIGSERIAL | PRIMARY KEY | Unique notification identifier |
| user_id | BIGINT | NOT NULL, FOREIGN KEY | References users.id |
| customer_id | BIGINT | NOT NULL, FOREIGN KEY | References customers.id |
| prediction_id | BIGINT | NULL, FOREIGN KEY | References churn_predictions.id |
| notification_type | VARCHAR(50) | NOT NULL | Type of notification |
| title | VARCHAR(100) | NOT NULL | Notification title |
| message | VARCHAR(500) | NOT NULL | Notification content |
| priority | VARCHAR(20) | NOT NULL | LOW / MEDIUM / HIGH |
| is_read | BOOLEAN | DEFAULT FALSE | Read status |
| sent_at | TIMESTAMP | NOT NULL | Time notification was generated |
| read_at | TIMESTAMP | NULL | Time notification was read |
| created_at | TIMESTAMP | NOT NULL | Record creation timestamp |

---

### Primary Key

- id

---

### Foreign Keys

- user_id → users(id)
- customer_id → customers(id)
- prediction_id → churn_predictions(id)

---

### Relationships

- One User can receive many Notifications.
- One Customer can generate many Notifications.
- One Prediction can generate multiple Notifications.

---

### Notification Types

- HIGH_CHURN_RISK
- RETENTION_ACTION_REQUIRED
- SUBSCRIPTION_EXPIRING
- PAYMENT_FAILED
- SYSTEM_ALERT

---

### Priority Levels

- LOW
- MEDIUM
- HIGH

---

### Notes

- Notifications are retained for audit purposes.
- Users can mark notifications as read.
- Notifications may be generated automatically by the AI engine or manually by administrators.

---

## 10. Audit Logs

### Purpose

Stores a history of important actions performed by users within the ChurnGuard AI system.

Audit logs improve security, accountability, troubleshooting, and compliance by recording who performed an action, what was changed, and when it happened.

---

### Columns

| Column Name | Data Type | Constraints | Description |
|-------------|-----------|-------------|-------------|
| id | BIGSERIAL | PRIMARY KEY | Unique audit log identifier |
| user_id | BIGINT | NOT NULL, FOREIGN KEY | References users.id |
| action | VARCHAR(100) | NOT NULL | Action performed |
| entity_name | VARCHAR(100) | NOT NULL | Name of the affected entity |
| entity_id | BIGINT | NULL | ID of the affected record |
| old_value | TEXT | NULL | Previous value before change |
| new_value | TEXT | NULL | New value after change |
| ip_address | VARCHAR(50) | NULL | User IP address |
| action_timestamp | TIMESTAMP | NOT NULL | Date and time of the action |
| created_at | TIMESTAMP | NOT NULL | Record creation timestamp |

---

### Primary Key

- id

---

### Foreign Key

- user_id → users(id)

---

### Relationships

- One User can generate many Audit Logs.

---

### Example Actions

- USER_LOGIN
- USER_LOGOUT
- CUSTOMER_CREATED
- CUSTOMER_UPDATED
- SUBSCRIPTION_CREATED
- SUBSCRIPTION_CANCELLED
- CHURN_PREDICTION_GENERATED
- RETENTION_ACTION_COMPLETED

---

### Notes

- Audit logs are append-only and should never be modified or deleted.
- They provide a complete history of important system events.
- Sensitive information such as passwords must never be stored in audit logs.