public class E_Store {
    public static void main(String[]args){
        class Address{
            private String cityName;
            private String countryName;
            private String houseNumber;
            private String street;
            private String state;
        }
        class User{
            private String age;
            private String emailAddress;
            private String homeAddress;
            private String name;
            private String password;
            private String phoneNumber;
        }
        class Customer extends User{
            private  <billingInformationList>
            private <shoppingCart>
        }
        class seller extends user{

        }
        class Admin extends user{

        }
        class shoppingCart{
            public String items;
        }
        class item{
            public int quantity;
            public String product;
        }
        class product{
            private String productId;
            private String productName;
            private double price;
            private String productDescription;
            private String productCategory;
        }
        public enum ProductCategory
                ELECTRONICS
                GROCERIES
                UTENSILS
                CLOTHING
        }
        class BiiingInfomation{
            private String receiverPhoneNumber;
            private String receiveName;
            private String deliveryAddress;
            private String creditCardInfomation;
        }
        public class CreditCardInformation;
             private String cardCvv;
             private String cardExpirationYear;
             private String cardExpirationMonth;
             private String creditCardNumber;
             private String nameOnCard;
             private String cardType;
        }
        public enum CardType;
                 MASTER_CARD
                 VISA_CARD
                 VERVE
                 AMERICA_EXPRESS
            }

                }