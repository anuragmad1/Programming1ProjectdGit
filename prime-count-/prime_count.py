print("Input a number: ", end="")
n = int(input())

x = 0  # This variable may or may not be needed in your solution
notprimenumberlist = []

# Compute your answer
for number in range(3,n+1):
    for divisblenumber in range(2,number):
        if number % divisblenumber == 0:
            notprimenumberlist.append(number)
            break

x = (n-1) - len(notprimenumberlist) 
            

    





# Output (don't forget to change x if necessary)
print("There are " + str(x) + " primes less than or equal to " + str(n) + ".")
