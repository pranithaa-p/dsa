1SELECT user_id, name, mail
2FROM Users
3WHERE REGEXP_LIKE(mail, '^[A-Za-z][A-Za-z0-9_.-]*@leetcode\.com$', 'c');