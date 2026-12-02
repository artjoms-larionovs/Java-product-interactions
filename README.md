# Java-product-interactions
The program processes information
about customers and ordered items and is capable of executing the following commands:
• add
Enter the customer ID, as well as the item name, price, and quantity, using the keyboard,
saving the entered information in the “orders” dictionary. The key for the “orders” dictionary is
the customer ID, and the value is a list of items ordered by that customer.
• print
Print information about customers and items.
• sum
 Enter a customer ID and display the total price of that customer's order. If
no customer with the entered ID exists, display the message “unknown client”
• inc
Enter the customer ID and the item name; the program must then increase the quantity of the entered item by one. Cases where multiple items share the same name may be
ignored. If there is no customer with the entered ID, display the message “unknown client.” If there is no item with the entered name, display the message “not found.”
• del
Enter the customer ID and the item name; the specified item will then be deleted from the corresponding customer's orders. Cases where multiple items share the same name may be
ignored. If there is no customer with the entered ID, display the message “unknown client.” If there is no item with the entered name, display the message “not found.”
• done
Exit the program.
