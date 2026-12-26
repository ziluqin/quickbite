\# QuickBite



QuickBite is a full-stack food ordering web application. Users can browse restaurants, search for dishes, create an account, manage a cart, and place a simulated order.



\- \*\*Demo video:\*\* \[Watch on YouTube](https://youtu.be/JFNl1fZK2Bc)

\- \*\*Live app:\*\* \[Open QuickBite](https://on-dbff65b5cc8742a388c3513e7791d5ec.ecs.us-east-2.on.aws)



\## Features



\- \*\*Restaurant discovery:\*\* browse restaurants, search by restaurant or dish name, filter by cuisine, and sort by name

\- \*\*Menus:\*\* view a restaurant's menu and search within it

\- \*\*Favorites:\*\* save restaurants in the browser with local storage

\- \*\*Accounts:\*\* sign up, log in, log out, and switch accounts, with login state kept in sync across browser tabs

\- \*\*Cart:\*\* add items to a cart that is stored in the database for each user

\- \*\*Checkout:\*\* review the cart, place a simulated order, and see a confirmation page (no real payment, and orders are not stored)

\- \*\*User experience:\*\* responsive layout, loading skeletons, empty and error states, and toast notifications



\## Tech Stack



| Area | Technologies |

| --- | --- |

| Frontend | React 19, TypeScript, Vite, React Router, TanStack Query |

| UI | Tailwind CSS, Radix UI, Lucide icons, Sonner |

| Backend | Java 21, Spring Boot 4, Spring MVC, Spring Security, Spring Data JDBC |

| Caching | Spring Cache with Caffeine |

| Database | PostgreSQL |

| Testing | JUnit 5, Mockito, Spring Boot Test |

| Build tools | Gradle, npm, Oxlint |

| Cloud and containers | Docker, Amazon ECR, Amazon ECS, Amazon RDS |



\## Architecture



```mermaid

flowchart LR

&#x20;   Browser\["Browser"] --> App\["Spring Boot on Amazon ECS<br/>React app and REST API"]

&#x20;   App --> Cache\["Caffeine cache"]

&#x20;   App --> DB\[("PostgreSQL on Amazon RDS")]

```



Spring Boot serves both the built React app and the REST API from the same origin. The backend is organized into controller, service, and repository layers.



\### Technical details



\- \*\*Authentication:\*\* Spring Security form login with server-side sessions. Passwords are hashed with bcrypt, and cart endpoints require login.

\- \*\*Caching:\*\* restaurant and cart data is cached in memory for 60 seconds. A user's cart cache is cleared when the cart changes.

\- \*\*Transactions:\*\* sign-up, add-to-cart, and checkout each run in a database transaction.

\- \*\*Frontend data:\*\* TanStack Query handles API requests, client-side caching, and refetching. Pages other than the home page are loaded on demand.



\## Project Structure



```text

.

├── OnlineOrder/                  # Spring Boot backend

│   ├── docker-compose.yml        # Local PostgreSQL database

│   └── src/

│       ├── main/java/            # Controllers, services, repositories, entities, DTOs

│       ├── main/resources/       # Configuration, SQL script, built frontend (public/)

│       └── test/java/            # Backend tests

└── quickbite/                    # React frontend

&#x20;   └── src/

&#x20;       ├── components/           # Shared and UI components

&#x20;       ├── lib/                  # API client, queries, session, and helpers

&#x20;       └── pages/                # Application pages

```



\## Database



| Table | Purpose |

| --- | --- |

| `customers` | User accounts |

| `authorities` | User roles |

| `restaurants` | Restaurant information |

| `menu\_items` | Dishes offered by each restaurant |

| `carts` | One cart per customer, with the total price |

| `order\_items` | Items and quantities in a cart |



The initialization script adds 3 restaurants and 30 menu items as sample data.



\## API Endpoints



| Method | Endpoint | Description | Login required |

| --- | --- | --- | --- |

| POST | `/signup` | Create an account | No |

| POST | `/login` | Log in | No |

| POST | `/logout` | Log out | No |

| GET | `/restaurants/menu` | Get all restaurants with their menus | No |

| GET | `/restaurant/{restaurantId}/menu` | Get the menu of one restaurant | No |

| GET | `/cart` | Get the current user's cart | Yes |

| POST | `/cart` | Add an item to the cart | Yes |

| POST | `/cart/checkout` | Place a simulated order and clear the cart | Yes |



\## Getting Started



\### Prerequisites



\- JDK 21

\- Docker

\- Node.js 22.12 or later (only needed for frontend development)



\### Run the application



Clone the repository and start the database:



```bash

git clone https://github.com/ziluqin/quickbite.git

cd quickbite/OnlineOrder

docker compose up -d

```



Start the application on Windows:



```powershell

.\\gradlew.bat bootRun

```



Or on macOS and Linux:



```bash

sh ./gradlew bootRun

```



Then open http://localhost:8080.



\### Environment variables



The default values work with the local Docker database.



| Variable | Default | Description |

| --- | --- | --- |

| `DATABASE\_URL` | `localhost` | Database host name |

| `DATABASE\_PORT` | `5432` | Database port |

| `DATABASE\_USERNAME` | `postgres` | Database user |

| `DATABASE\_PASSWORD` | Local development password | Database password |

| `INIT\_DB` | `always` | Recreates all tables with sample data on startup. Set to `never` to keep existing data. |



\### Frontend development



Keep the backend running, then open another terminal in the repository root:



```bash

cd quickbite

npm install

npm run dev

```



The Vite development server forwards API requests to the backend on port 8080.



To update the frontend served by Spring Boot, run `npm run build` and replace the contents of `OnlineOrder/src/main/resources/public` with the contents of `quickbite/dist`.



\### Run the tests



Start the database first, then run this in the `OnlineOrder` folder:



```bash

sh ./gradlew test

```



On Windows, use `.\\gradlew.bat test`.



The tests cover the cart service with mocked repositories and check that the full application starts correctly.



\## Deployment



The application is deployed on AWS:



1\. The React app is built and copied into the Spring Boot project.

2\. Spring Boot's Gradle plugin packages the application as a container image.

3\. The image is pushed to Amazon ECR.

4\. Amazon ECS runs the container, which connects to PostgreSQL on Amazon RDS.

