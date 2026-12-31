package edu.kit.aifb.atks.mensascraper.lib;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.ZoneId;

/**
 * Enum representing supported canteens.
 * TODO: implement others
 */
@Getter
@AllArgsConstructor
public enum MensaLocation {
    /** SW KA Mensa am Adenauerring */
    ADENAUERRING("mensa_adenauerring", ZoneId.of("Europe/Berlin"));

    private final String key;
    private final ZoneId zoneId;
}
