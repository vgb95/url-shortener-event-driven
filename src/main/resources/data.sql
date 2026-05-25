INSERT INTO urls (id, original_url, short_code, created_at, expires_at, click_count) VALUES
(1,  'https://github.com/anomalyco/opencode',           'github',  CURRENT_TIMESTAMP, NULL,                            42),
(2,  'https://docs.spring.io/spring-boot/index.html',   'spring',  CURRENT_TIMESTAMP, NULL,                            15),
(3,  'https://news.ycombinator.com',                     'hacker',  CURRENT_TIMESTAMP, DATEADD('DAY', 30, CURRENT_TIMESTAMP), 7),
(4,  'https://www.baeldung.com',                         'baeldng', CURRENT_TIMESTAMP, NULL,                            0);
