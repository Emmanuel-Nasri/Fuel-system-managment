package services;

import java.math.BigDecimal;

public interface MeterReader {
    /**
     * Reads the volume delivered from the meter.
     * @return volume in liters
     */
    BigDecimal readVolume();
}
