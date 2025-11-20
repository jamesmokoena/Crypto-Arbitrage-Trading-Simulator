import org.example.model.Trade;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;

class TradeTest {

    @Test
    void shouldCalculateTotalValueCorrectly(){
        Trade trade = new Trade("Binance", "BTC", BigDecimal.valueOf(50000),
                BigDecimal.valueOf(0.1), true);
        assertThat(trade.getTotalValue()).isEqualByComparingTo(BigDecimal.valueOf(5000));
    }

    @Test
    void shouldSetTimestampAutomatically() {
        Trade trade = new Trade("Binance", "BTC", BigDecimal.valueOf(50000), BigDecimal.valueOf(0.1), true);
        assertThat(trade.getTimestamp()).isNotNull();
    }

}
