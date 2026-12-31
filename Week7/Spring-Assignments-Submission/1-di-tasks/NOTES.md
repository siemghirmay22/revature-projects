# Task 3: Removing `<context:annotation-config/>`

With the line, the employee prints with the full address. Without it, the output shows `address=null`. Spring no longer processes `@Autowired`, so the address is never injected. The id, name and salary still print because they are set with `<property>` tags in the XML.
