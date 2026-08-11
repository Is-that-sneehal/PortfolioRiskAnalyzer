import java.math.BigDecimal;

public class Asset{
   private String  symbol;
    private int quantity;
    private BigDecimal price;

public Asset(String symbol,int quantity,BigDecimal price){
    this.symbol = symbol;
    this.quantity = quantity;
    this.price = price;
}


public BigDecimal getValue(){
    return this.price.multiply(BigDecimal.valueOf(quantity));
}

public String getSymbol(){
    return this.symbol;
}
public int getQuantity(){
    return this.quantity;
}
public BigDecimal getPrice(){
    return this.price;
}

}