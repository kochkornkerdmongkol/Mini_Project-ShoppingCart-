package Lib;
import Lib.Discount.*;
import java.util.ArrayList;


/**
 * คลาสสำหรับจัดการโปรโมชันและคำนวณราคา
 */


public class PricingService {
    private record strategyRule(String suk, DiscountStrategy strategy){}
    private final ArrayList<strategyRule> strategies = new ArrayList<>();
    private final DefaultPricingStrategy defulStrategy = new DefaultPricingStrategy();
    
   
   /**
    * ลงทะเบียนกลยุทธ์ส่วนลดสำหรับ SUK ที่กำหนด
    *หากมีโปรโมชันสำหรับ SUK นี้อยู่แล้ว จะถูกแทนที่ด้วยอันใหม่
    *@param suk รหัสสินค้าที่ต้องการผูกกับโปรโมชัน
    *@param strategy กลยุทธ์ส่วนลดที่จะใช้
    */
   
   
    public void addStrategy(String suk, DiscountStrategy strategy){
        strategyRule ruleToRemove = null;
        for (strategyRule rule : strategies){
            if (rule.suk().equals(suk)){
                ruleToRemove = rule;
                break;
            }
        }
       if (ruleToRemove != null) {
          strategies.remove(ruleToRemove);
       }
       strategies.add(new strategyRule(suk, strategy));
     }
     /**
      * คำนวณราคาสุทธิของสินค้า 1 รายการโดยใช้กลยุทธ์ที่เหมาะสม
      *@param item รายการสินค้าที่ต้องการคำนวณราคา
      *@return ราคาสุทธิหลังหักส่วนลด
      */
    public double calculateItemPrice(CartItem item){
        String suk = item.getProduct().getProductId();
        for (strategyRule rule : strategies){
            if (rule.suk().equals(suk)) {
                return rule.strategy().calculatePrice(item);
            }
        }
        return defulStrategy.calculatePrice(item);
    }
    
    }
 

