# Java Stream API Practice Set

![Java](https://img.shields.io/badge/Java-21-orange) ![JUnit 5](https://img.shields.io/badge/tests-JUnit%205-green) ![Build](https://github.com/sdev0011/stream-api-practice-set/actions/workflows/build.yml/badge.svg)

These are 20 Java Stream API problems built on a small **payments dataset** (accounts, credits, debits, multi-currency, failed and pending transactions). They are grouped into four difficulty levels. Every problem has a JUnit 5 test, so a solution counts as correct only when its test passes.

The scenarios come from real payment-processing work: settlement totals per currency, net balance per account, daily volume, failure rates, and a simple fraud-review check.

## Levels

| Level | Topics | Problems |
|-------|--------|----------|
| 1. Easy | `filter`, `map`, `distinct`, `sorted`, `count`, `anyMatch` | 5 |
| 2. Medium | `groupingBy` + downstream collectors, `reducing`, `partitioningBy`, multi-key `Comparator`, joining two lists | 5 |
| 3. Hard | `toMap` with merge functions, `TreeMap` map factories, `Optional` pipelines, grouping by derived keys | 5 |
| 4. Expert | `Collectors.teeing`, a custom `Collector` that works on parallel streams, `IntStream` sliding windows, sorting map entries, nested grouping | 5 |

## Progress

| # | Problem | Status |
|---|---------|--------|
| E1 | Successful transactions | ⬜ |
| E2 | Distinct merchant categories | ⬜ |
| E3 | Count failed | ⬜ |
| E4 | Ids above a threshold | ⬜ |
| E5 | Account has a pending transaction | ⬜ |
| M1 | Successful total per currency (`BigDecimal`) | ⬜ |
| M2 | Ids grouped by status | ⬜ |
| M3 | Top N by amount, ties broken by id | ⬜ |
| M4 | Count large vs small (`partitioningBy`) | ⬜ |
| M5 | Customers who spent in a category (join) | ⬜ |
| H1 | Net balance per account | ⬜ |
| H2 | Largest transaction per account (`toMap` merge) | ⬜ |
| H3 | Daily volume, sorted by date | ⬜ |
| H4 | Second-highest distinct amount | ⬜ |
| H5 | Average debit per category | ⬜ |
| X1 | Min and max in one pass (`teeing`) | ⬜ |
| X2 | Custom `Collector`, parallel-safe | ⬜ |
| X3 | Sliding-window sums | ⬜ |
| X4 | Failure rate per account, ordered | ⬜ |
| X5 | Accounts debiting in multiple currencies | ⬜ |

## Project layout

```
src/main/java/com/sdev/streams/
├── model/      Transaction, Account, Currency, TxnType, TxnStatus (records and enums)
├── data/       SampleData: the fixed dataset all problems use
└── problems/   Level1Easy … Level4Expert: one static method per problem
src/test/java/com/sdev/streams/problems/
└── Level1EasyTest … Level4ExpertTest
```

## Running

You need JDK 21 and Maven.

```bash
mvn test                          # run everything
mvn test -Dtest=Level1EasyTest    # run one level
mvn test -Dtest='Level2MediumTest#topNByAmount'   # run one problem
```

Each unsolved method throws `UnsupportedOperationException("Not solved yet")`, so its test fails until you solve it.

## Rules I follow

- Solve each problem with a single stream pipeline where reasonable; no `for` loops.
- Money is `BigDecimal`, never `double`. The only exception is averages.
- No mutation of shared state inside lambdas.
