package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.groups;

import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.LongExposureAction;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.LongPositionAction;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.NetExposureAction;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.NetPositionAction;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.ShortExposureAction;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.ShortPositionAction;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Codec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Flyweight;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Set Group Risk Limits Occurrence.
 *
 * <p>
 * The guide states this block as (1 to 100 occurrences).
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class SetGroupRiskLimitsOccurrenceEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 76;

    /**
     * Where {@link #trader()} starts, from the entry's start.
     */
    public static final int TRADER_OFFSET = 0;

    /**
     * Where {@link #group()} starts, from the entry's start.
     */
    public static final int GROUP_OFFSET = 4;

    /**
     * Where {@link #netExposureAction()} starts, from the entry's start.
     */
    public static final int NET_EXPOSURE_ACTION_OFFSET = 6;

    /**
     * Where {@link #longExposureAction()} starts, from the entry's start.
     */
    public static final int LONG_EXPOSURE_ACTION_OFFSET = 7;

    /**
     * Where {@link #shortExposureAction()} starts, from the entry's start.
     */
    public static final int SHORT_EXPOSURE_ACTION_OFFSET = 8;

    /**
     * Where {@link #netPositionAction()} starts, from the entry's start.
     */
    public static final int NET_POSITION_ACTION_OFFSET = 9;

    /**
     * Where {@link #longPositionAction()} starts, from the entry's start.
     */
    public static final int LONG_POSITION_ACTION_OFFSET = 10;

    /**
     * Where {@link #shortPositionAction()} starts, from the entry's start.
     */
    public static final int SHORT_POSITION_ACTION_OFFSET = 11;

    /**
     * Where {@link #maximumOrderQuantity()} starts, from the entry's start.
     */
    public static final int MAXIMUM_ORDER_QUANTITY_OFFSET = 12;

    /**
     * Where {@link #netPositionLimit()} starts, from the entry's start.
     */
    public static final int NET_POSITION_LIMIT_OFFSET = 20;

    /**
     * Where {@link #longPositionLimit()} starts, from the entry's start.
     */
    public static final int LONG_POSITION_LIMIT_OFFSET = 28;

    /**
     * Where {@link #shortPositionLimit()} starts, from the entry's start.
     */
    public static final int SHORT_POSITION_LIMIT_OFFSET = 36;

    /**
     * Where {@link #netExposureLimit()} starts, from the entry's start.
     */
    public static final int NET_EXPOSURE_LIMIT_OFFSET = 44;

    /**
     * Where {@link #longExposureLimit()} starts, from the entry's start.
     */
    public static final int LONG_EXPOSURE_LIMIT_OFFSET = 54;

    /**
     * Where {@link #shortExposureLimit()} starts, from the entry's start.
     */
    public static final int SHORT_EXPOSURE_LIMIT_OFFSET = 64;

    private final TextView traderView = new TextView(4, (byte) '0', true, false);

    private final TextView groupView = new TextView(2, (byte) '0', true, false);

    private final TextView netExposureLimitView = new TextView(10, (byte) ' ', true, true);

    private final TextView longExposureLimitView = new TextView(10, (byte) ' ', true, true);

    private final TextView shortExposureLimitView = new TextView(10, (byte) ' ', true, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public SetGroupRiskLimitsOccurrenceEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Last four (4) Characters of the Trader ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView trader() {
        return traderView.wrap(buffer, offset + TRADER_OFFSET);
    }

    /**
     * Last four (4) Characters of the Trader ID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long traderRaw() {
        return (Codec.getIntBE(buffer, offset + TRADER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupRaw() {
        return (Codec.getShortBE(buffer, offset + GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value, or null when the protocol declares none for {@link #netExposureActionRaw()}
     */
    public NetExposureAction netExposureAction() {
        return NetExposureAction.get(netExposureActionRaw());
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value as it was sent
     */
    public char netExposureActionRaw() {
        return (char) (buffer.getByte(offset + NET_EXPOSURE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value, or null when the protocol declares none for {@link #longExposureActionRaw()}
     */
    public LongExposureAction longExposureAction() {
        return LongExposureAction.get(longExposureActionRaw());
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value as it was sent
     */
    public char longExposureActionRaw() {
        return (char) (buffer.getByte(offset + LONG_EXPOSURE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value, or null when the protocol declares none for {@link #shortExposureActionRaw()}
     */
    public ShortExposureAction shortExposureAction() {
        return ShortExposureAction.get(shortExposureActionRaw());
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value as it was sent
     */
    public char shortExposureActionRaw() {
        return (char) (buffer.getByte(offset + SHORT_EXPOSURE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value, or null when the protocol declares none for {@link #netPositionActionRaw()}
     */
    public NetPositionAction netPositionAction() {
        return NetPositionAction.get(netPositionActionRaw());
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value as it was sent
     */
    public char netPositionActionRaw() {
        return (char) (buffer.getByte(offset + NET_POSITION_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value, or null when the protocol declares none for {@link #longPositionActionRaw()}
     */
    public LongPositionAction longPositionAction() {
        return LongPositionAction.get(longPositionActionRaw());
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value as it was sent
     */
    public char longPositionActionRaw() {
        return (char) (buffer.getByte(offset + LONG_POSITION_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value, or null when the protocol declares none for {@link #shortPositionActionRaw()}
     */
    public ShortPositionAction shortPositionAction() {
        return ShortPositionAction.get(shortPositionActionRaw());
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value as it was sent
     */
    public char shortPositionActionRaw() {
        return (char) (buffer.getByte(offset + SHORT_POSITION_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Number of contracts or shares
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long maximumOrderQuantity() {
        return Codec.getDigits(buffer, offset + MAXIMUM_ORDER_QUANTITY_OFFSET, 8);
    }

    /**
     * Number of contracts or shares
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long netPositionLimit() {
        return Codec.getDigits(buffer, offset + NET_POSITION_LIMIT_OFFSET, 8);
    }

    /**
     * Number of contracts or shares
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long longPositionLimit() {
        return Codec.getDigits(buffer, offset + LONG_POSITION_LIMIT_OFFSET, 8);
    }

    /**
     * Number of contracts or shares
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long shortPositionLimit() {
        return Codec.getDigits(buffer, offset + SHORT_POSITION_LIMIT_OFFSET, 8);
    }

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView netExposureLimit() {
        return netExposureLimitView.wrap(buffer, offset + NET_EXPOSURE_LIMIT_OFFSET);
    }

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView longExposureLimit() {
        return longExposureLimitView.wrap(buffer, offset + LONG_EXPOSURE_LIMIT_OFFSET);
    }

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView shortExposureLimit() {
        return shortExposureLimitView.wrap(buffer, offset + SHORT_EXPOSURE_LIMIT_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("trader=").append(trader());
        builder.append(", group=").append(group());
        NetExposureAction netExposureAction = netExposureAction();
        if (netExposureAction == null) {
            builder.append(", netExposureAction=").append(netExposureActionRaw());
        }
        else {
            builder.append(", netExposureAction=").append(netExposureAction.name());
        }
        LongExposureAction longExposureAction = longExposureAction();
        if (longExposureAction == null) {
            builder.append(", longExposureAction=").append(longExposureActionRaw());
        }
        else {
            builder.append(", longExposureAction=").append(longExposureAction.name());
        }
        ShortExposureAction shortExposureAction = shortExposureAction();
        if (shortExposureAction == null) {
            builder.append(", shortExposureAction=").append(shortExposureActionRaw());
        }
        else {
            builder.append(", shortExposureAction=").append(shortExposureAction.name());
        }
        NetPositionAction netPositionAction = netPositionAction();
        if (netPositionAction == null) {
            builder.append(", netPositionAction=").append(netPositionActionRaw());
        }
        else {
            builder.append(", netPositionAction=").append(netPositionAction.name());
        }
        LongPositionAction longPositionAction = longPositionAction();
        if (longPositionAction == null) {
            builder.append(", longPositionAction=").append(longPositionActionRaw());
        }
        else {
            builder.append(", longPositionAction=").append(longPositionAction.name());
        }
        ShortPositionAction shortPositionAction = shortPositionAction();
        if (shortPositionAction == null) {
            builder.append(", shortPositionAction=").append(shortPositionActionRaw());
        }
        else {
            builder.append(", shortPositionAction=").append(shortPositionAction.name());
        }
        builder.append(", maximumOrderQuantity=");
        Codec.appendText(builder, buffer, offset + MAXIMUM_ORDER_QUANTITY_OFFSET, 8);
        builder.append(", netPositionLimit=");
        Codec.appendText(builder, buffer, offset + NET_POSITION_LIMIT_OFFSET, 8);
        builder.append(", longPositionLimit=");
        Codec.appendText(builder, buffer, offset + LONG_POSITION_LIMIT_OFFSET, 8);
        builder.append(", shortPositionLimit=");
        Codec.appendText(builder, buffer, offset + SHORT_POSITION_LIMIT_OFFSET, 8);
        builder.append(", netExposureLimit=").append(netExposureLimit());
        builder.append(", longExposureLimit=").append(longExposureLimit());
        builder.append(", shortExposureLimit=").append(shortExposureLimit());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
