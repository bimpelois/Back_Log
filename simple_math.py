choice=int(input("Enter choice from 1 to 4:"))

nums1=int(input("Enter number"))
nums2=int(input("Enter number"))

match(choice):
    case 1:
        print(f"d%-d%=d%" , nums1,nums2, (nums1-nums2))
    case 2:
        print(f"d%+d%=d%" , nums1,nums2, (nums1+nums2))
    case 3:
        print(f"d%*d%=d%" , nums1,nums2, (nums1*nums2))
    case 4:
        print(f"d%/d%=d%" , nums1,nums2, (nums1/nums2))

