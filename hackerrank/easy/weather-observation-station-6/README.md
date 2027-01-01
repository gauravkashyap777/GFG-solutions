# Weather Observation Station 6

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Query the list of *CITY* names starting with vowels (i.e., `a`, `e`, `i`, `o`, or `u`) from **STATION**. Your result *cannot* contain duplicates.

**Input Format**

The **STATION** table is described as follows:

<img src="https://s3.amazonaws.com/hr-challenge-images/9336/1449345840-5f0a551030-Station.jpg" title="Station.jpg" />

where *LAT\_N* is the northern latitude and *LONG\_W* is the western longitude.

**Constraints**

 

**Output Format**

## Solution

**Language:** SQL  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2027-01-01T19:52:27.556Z  

```sql
/*
Enter your query here.
*/


SELECT DISTINCT CITY  FROM STATION
WHERE CITY  REGEXP'^[AEIOUaeiou]';

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/weather-observation-station-6/problem)