def chatbot():
    print("Hello, How can I help you today? !!! ")
    
    while(True):
        user =input("You : ").lower()
        
        if ("hello" in user or "hi" in user ):
            print("Bot: Hello, Welcome to goodluck cafe")
        elif("order" in user or "menu" in user):
            print("1) Coffee       \t 200/-")
            print("2) Tea          \t 100/-")
            print("3) Sandwich     \t 150/-")
            print("4) Hot Chocolate\t 250/-")
            print("5) donut        \t 300/-")
        elif("price" in user ):
            print("1) Coffee       \t 200/-")
            print("2) Tea          \t 100/-")
            print("3) Sandwich     \t 150/-")
            print("4) Hot Chocolate\t 250/-")
            print("5) donut        \t 300/-")
            
        elif("location" in user or "address" in user):
            print("Bot: GoodLuck Cafe, FC Road, Pune")
        elif("time" in user or "timing" in user):
            print("Bot: Open from 7:00 am to 9:00 pm from Monday to Sunday")
            
        elif("delivery" in user ):
            print("Bot: Free home Delivery up to 2 KM from Shop")
        elif("exit" in user or "bye" in user  ):
            print("Bot: Thank you! Have a Nice Visited Again ")
            break
        else:
            print("Bot: I did not understand the question")
            
            
chatbot()            
            
            
    