print("Input a number: ", end="")
n = int(input())

x = 0  # This variable may or may not be needed in your solution
notprimenumberlist = []

# Compute your answer
primes = set()

for i in range(2, n+1):
    is_prime = True
    for j in primes:
        if i % j == 0:
            is_prime = False #Athought it found out that is is false it still goes through every other numbe rin the loop. 
            break # i added this break
    if is_prime:
        primes.add(i)
            

    





# Output (don't forget to change x if necessary)
print("There are " + str(len(primes)) + " primes less than or equal to " + str(n) + ".")
