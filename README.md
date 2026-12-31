
# Video Game Store API

The backend for an online video game store, built with Java, Spring Boot and MySQL. I added the categories feature, fixed two bugs in the product search and stock updates, and wrote unit tests.

## Home Page

<img width="1500" height="802" alt="home" src="https://github.com/user-attachments/assets/0f6cae76-4921-40ed-a68f-979fdc88830f" />


## Filter by Price
<img width="1500" height="802" alt="filter" src="https://github.com/user-attachments/assets/7cd7c153-183e-493d-bad6-86fa49e5328e" />



## Bug Fix Tests: 26 of 26 Passed
<img width="1500" height="843" alt="insomnia-bugs" src="https://github.com/user-attachments/assets/8cc9efe8-1e88-4a57-8a37-d5309238a8f2" />



## Categories Tests: 36 of 36 Passed

<img width="1500" height="844" alt="insomnia-categories" src="https://github.com/user-attachments/assets/2dc4db28-1c3d-4d81-b669-2ee8f58d1567" />


## What I Built

- **Categories:** everyone can view them, but only an admin can add, update or delete them.
- **Unit tests:** 3 tests that check my bug fixes still work.

| Method | URL | Who can use it |
|---|---|---|
| GET | /categories | Everyone |
| GET | /categories/{id} | Everyone |
| GET | /categories/{id}/products | Everyone |
| POST | /categories | Admin only |
| PUT | /categories/{id} | Admin only |
| DELETE | /categories/{id} | Admin only |

## Bugs I Fixed

1. **Missing products:** the search only showed featured products. I removed that filter, so now every matching product shows up.
2. **Stock not saving:** the update skipped the stock number. I added the missing line, so now it saves.

## How It Works

```mermaid
flowchart LR
    A[Website] --> B[Controller]
    B --> C[Service]
    C --> D[Repository]
    D --> E[(MySQL)]
```

## Interesting Piece of Code

```java
return products.stream()
               .filter(p -> minPrice == null || p.getPrice().compareTo(minPrice) >= 0)
               .filter(p -> maxPrice == null || p.getPrice().compareTo(maxPrice) <= 0)
               .filter(p -> subCategory == null || subCategory.equalsIgnoreCase(p.getSubCategory()))
               .toList();
```

This is the product search. If the user leaves an option empty, that filter lets every product through.

## How to Run It

1. Run `database/create_database_videogamestore.sql` in MySQL Workbench.
2. Set the environment variables `DB_NAME`, `DB_USERNAME` and `DB_PASSWORD`.
3. Run `ECommerceApplication` and go to `http://localhost:8080/products`.

## Future Features

1. Shopping cart
2. Checkout
3. User profile page

## Acknowledgments

I used Claude (AI) to help me write code, debug and write this README.
