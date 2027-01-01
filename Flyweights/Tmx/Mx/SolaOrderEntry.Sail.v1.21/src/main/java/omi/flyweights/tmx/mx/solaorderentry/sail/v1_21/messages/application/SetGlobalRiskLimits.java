package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.DefaultLongExposureAction;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.DefaultLongPositionAction;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.DefaultNetExposureAction;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.DefaultNetPositionAction;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.DefaultShortExposureAction;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.DefaultShortPositionAction;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.GlobalNetExposureAction;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Codec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Flyweight;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.TextView;

/**
 * Represents the SetGlobalRiskLimits message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SetGlobalRiskLimits extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Set Global Risk Limits";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 101;

    /**
     * Where {@link #userTimestampLocalHhmmss()} starts, from the message's start.
     */
    public static final int USER_TIMESTAMP_LOCAL_HHMMSS_OFFSET = 0;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 6;

    /**
     * Where {@link #userSequenceId()} starts, from the message's start.
     */
    public static final int USER_SEQUENCE_ID_OFFSET = 14;

    /**
     * Where {@link #globalNetExposureAction()} starts, from the message's start.
     */
    public static final int GLOBAL_NET_EXPOSURE_ACTION_OFFSET = 22;

    /**
     * Where {@link #defaultNetExposureAction()} starts, from the message's start.
     */
    public static final int DEFAULT_NET_EXPOSURE_ACTION_OFFSET = 23;

    /**
     * Where {@link #defaultLongExposureAction()} starts, from the message's start.
     */
    public static final int DEFAULT_LONG_EXPOSURE_ACTION_OFFSET = 24;

    /**
     * Where {@link #defaultShortExposureAction()} starts, from the message's start.
     */
    public static final int DEFAULT_SHORT_EXPOSURE_ACTION_OFFSET = 25;

    /**
     * Where {@link #defaultNetPositionAction()} starts, from the message's start.
     */
    public static final int DEFAULT_NET_POSITION_ACTION_OFFSET = 26;

    /**
     * Where {@link #defaultLongPositionAction()} starts, from the message's start.
     */
    public static final int DEFAULT_LONG_POSITION_ACTION_OFFSET = 27;

    /**
     * Where {@link #defaultShortPositionAction()} starts, from the message's start.
     */
    public static final int DEFAULT_SHORT_POSITION_ACTION_OFFSET = 28;

    /**
     * Where {@link #globalNetExposureLimit()} starts, from the message's start.
     */
    public static final int GLOBAL_NET_EXPOSURE_LIMIT_OFFSET = 29;

    /**
     * Where {@link #defaultMaximumOrderQuantity()} starts, from the message's start.
     */
    public static final int DEFAULT_MAXIMUM_ORDER_QUANTITY_OFFSET = 39;

    /**
     * Where {@link #defaultNetExposureLimit()} starts, from the message's start.
     */
    public static final int DEFAULT_NET_EXPOSURE_LIMIT_OFFSET = 47;

    /**
     * Where {@link #defaultLongExposureLimit()} starts, from the message's start.
     */
    public static final int DEFAULT_LONG_EXPOSURE_LIMIT_OFFSET = 57;

    /**
     * Where {@link #defaultShortExposureLimit()} starts, from the message's start.
     */
    public static final int DEFAULT_SHORT_EXPOSURE_LIMIT_OFFSET = 67;

    /**
     * Where {@link #defaultNetPositionLimit()} starts, from the message's start.
     */
    public static final int DEFAULT_NET_POSITION_LIMIT_OFFSET = 77;

    /**
     * Where {@link #defaultLongPositionLimit()} starts, from the message's start.
     */
    public static final int DEFAULT_LONG_POSITION_LIMIT_OFFSET = 85;

    /**
     * Where {@link #defaultShortPositionLimit()} starts, from the message's start.
     */
    public static final int DEFAULT_SHORT_POSITION_LIMIT_OFFSET = 93;

    private final TextView traderIdView = new TextView(8, (byte) '0', true, false);

    private final TextView globalNetExposureLimitView = new TextView(10, (byte) ' ', true, true);

    private final TextView defaultNetExposureLimitView = new TextView(10, (byte) ' ', true, true);

    private final TextView defaultLongExposureLimitView = new TextView(10, (byte) ' ', true, true);

    private final TextView defaultShortExposureLimitView = new TextView(10, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SetGlobalRiskLimits() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * User message or trading engine timestamp, Local, HHMMSS
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long userTimestampLocalHhmmss() {
        return Codec.getClock(buffer, offset + USER_TIMESTAMP_LOCAL_HHMMSS_OFFSET, 6, "hhiiss");
    }

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderId() {
        return traderIdView.wrap(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long traderIdRaw() {
        return Codec.getLongBE(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Identifies all the incoming business messages for one connection. Must be sequential and start at 1 at the beginning of the day. Used by SOLA® to track gaps in message sequence.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long userSequenceId() {
        return Codec.getDigits(buffer, offset + USER_SEQUENCE_ID_OFFSET, 8);
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value, or null when the protocol declares none for {@link #globalNetExposureActionRaw()}
     */
    public GlobalNetExposureAction globalNetExposureAction() {
        return GlobalNetExposureAction.get(globalNetExposureActionRaw());
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value as it was sent
     */
    public char globalNetExposureActionRaw() {
        return (char) (buffer.getByte(offset + GLOBAL_NET_EXPOSURE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value, or null when the protocol declares none for {@link #defaultNetExposureActionRaw()}
     */
    public DefaultNetExposureAction defaultNetExposureAction() {
        return DefaultNetExposureAction.get(defaultNetExposureActionRaw());
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value as it was sent
     */
    public char defaultNetExposureActionRaw() {
        return (char) (buffer.getByte(offset + DEFAULT_NET_EXPOSURE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value, or null when the protocol declares none for {@link #defaultLongExposureActionRaw()}
     */
    public DefaultLongExposureAction defaultLongExposureAction() {
        return DefaultLongExposureAction.get(defaultLongExposureActionRaw());
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value as it was sent
     */
    public char defaultLongExposureActionRaw() {
        return (char) (buffer.getByte(offset + DEFAULT_LONG_EXPOSURE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value, or null when the protocol declares none for {@link #defaultShortExposureActionRaw()}
     */
    public DefaultShortExposureAction defaultShortExposureAction() {
        return DefaultShortExposureAction.get(defaultShortExposureActionRaw());
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value as it was sent
     */
    public char defaultShortExposureActionRaw() {
        return (char) (buffer.getByte(offset + DEFAULT_SHORT_EXPOSURE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value, or null when the protocol declares none for {@link #defaultNetPositionActionRaw()}
     */
    public DefaultNetPositionAction defaultNetPositionAction() {
        return DefaultNetPositionAction.get(defaultNetPositionActionRaw());
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value as it was sent
     */
    public char defaultNetPositionActionRaw() {
        return (char) (buffer.getByte(offset + DEFAULT_NET_POSITION_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value, or null when the protocol declares none for {@link #defaultLongPositionActionRaw()}
     */
    public DefaultLongPositionAction defaultLongPositionAction() {
        return DefaultLongPositionAction.get(defaultLongPositionActionRaw());
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value as it was sent
     */
    public char defaultLongPositionActionRaw() {
        return (char) (buffer.getByte(offset + DEFAULT_LONG_POSITION_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value, or null when the protocol declares none for {@link #defaultShortPositionActionRaw()}
     */
    public DefaultShortPositionAction defaultShortPositionAction() {
        return DefaultShortPositionAction.get(defaultShortPositionActionRaw());
    }

    /**
     * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
     *
     * @return the value as it was sent
     */
    public char defaultShortPositionActionRaw() {
        return (char) (buffer.getByte(offset + DEFAULT_SHORT_POSITION_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView globalNetExposureLimit() {
        return globalNetExposureLimitView.wrap(buffer, offset + GLOBAL_NET_EXPOSURE_LIMIT_OFFSET);
    }

    /**
     * Number of contracts or shares
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long defaultMaximumOrderQuantity() {
        return Codec.getDigits(buffer, offset + DEFAULT_MAXIMUM_ORDER_QUANTITY_OFFSET, 8);
    }

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView defaultNetExposureLimit() {
        return defaultNetExposureLimitView.wrap(buffer, offset + DEFAULT_NET_EXPOSURE_LIMIT_OFFSET);
    }

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView defaultLongExposureLimit() {
        return defaultLongExposureLimitView.wrap(buffer, offset + DEFAULT_LONG_EXPOSURE_LIMIT_OFFSET);
    }

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView defaultShortExposureLimit() {
        return defaultShortExposureLimitView.wrap(buffer, offset + DEFAULT_SHORT_EXPOSURE_LIMIT_OFFSET);
    }

    /**
     * Number of contracts or shares
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long defaultNetPositionLimit() {
        return Codec.getDigits(buffer, offset + DEFAULT_NET_POSITION_LIMIT_OFFSET, 8);
    }

    /**
     * Number of contracts or shares
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long defaultLongPositionLimit() {
        return Codec.getDigits(buffer, offset + DEFAULT_LONG_POSITION_LIMIT_OFFSET, 8);
    }

    /**
     * Number of contracts or shares
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long defaultShortPositionLimit() {
        return Codec.getDigits(buffer, offset + DEFAULT_SHORT_POSITION_LIMIT_OFFSET, 8);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userTimestampLocalHhmmss=");
        Codec.appendText(builder, buffer, offset + USER_TIMESTAMP_LOCAL_HHMMSS_OFFSET, 6);
        builder.append(", traderId=").append(traderId());
        builder.append(", userSequenceId=");
        Codec.appendText(builder, buffer, offset + USER_SEQUENCE_ID_OFFSET, 8);
        GlobalNetExposureAction globalNetExposureAction = globalNetExposureAction();
        if (globalNetExposureAction == null) {
            builder.append(", globalNetExposureAction=").append(globalNetExposureActionRaw());
        }
        else {
            builder.append(", globalNetExposureAction=").append(globalNetExposureAction.name());
        }
        DefaultNetExposureAction defaultNetExposureAction = defaultNetExposureAction();
        if (defaultNetExposureAction == null) {
            builder.append(", defaultNetExposureAction=").append(defaultNetExposureActionRaw());
        }
        else {
            builder.append(", defaultNetExposureAction=").append(defaultNetExposureAction.name());
        }
        DefaultLongExposureAction defaultLongExposureAction = defaultLongExposureAction();
        if (defaultLongExposureAction == null) {
            builder.append(", defaultLongExposureAction=").append(defaultLongExposureActionRaw());
        }
        else {
            builder.append(", defaultLongExposureAction=").append(defaultLongExposureAction.name());
        }
        DefaultShortExposureAction defaultShortExposureAction = defaultShortExposureAction();
        if (defaultShortExposureAction == null) {
            builder.append(", defaultShortExposureAction=").append(defaultShortExposureActionRaw());
        }
        else {
            builder.append(", defaultShortExposureAction=").append(defaultShortExposureAction.name());
        }
        DefaultNetPositionAction defaultNetPositionAction = defaultNetPositionAction();
        if (defaultNetPositionAction == null) {
            builder.append(", defaultNetPositionAction=").append(defaultNetPositionActionRaw());
        }
        else {
            builder.append(", defaultNetPositionAction=").append(defaultNetPositionAction.name());
        }
        DefaultLongPositionAction defaultLongPositionAction = defaultLongPositionAction();
        if (defaultLongPositionAction == null) {
            builder.append(", defaultLongPositionAction=").append(defaultLongPositionActionRaw());
        }
        else {
            builder.append(", defaultLongPositionAction=").append(defaultLongPositionAction.name());
        }
        DefaultShortPositionAction defaultShortPositionAction = defaultShortPositionAction();
        if (defaultShortPositionAction == null) {
            builder.append(", defaultShortPositionAction=").append(defaultShortPositionActionRaw());
        }
        else {
            builder.append(", defaultShortPositionAction=").append(defaultShortPositionAction.name());
        }
        builder.append(", globalNetExposureLimit=").append(globalNetExposureLimit());
        builder.append(", defaultMaximumOrderQuantity=");
        Codec.appendText(builder, buffer, offset + DEFAULT_MAXIMUM_ORDER_QUANTITY_OFFSET, 8);
        builder.append(", defaultNetExposureLimit=").append(defaultNetExposureLimit());
        builder.append(", defaultLongExposureLimit=").append(defaultLongExposureLimit());
        builder.append(", defaultShortExposureLimit=").append(defaultShortExposureLimit());
        builder.append(", defaultNetPositionLimit=");
        Codec.appendText(builder, buffer, offset + DEFAULT_NET_POSITION_LIMIT_OFFSET, 8);
        builder.append(", defaultLongPositionLimit=");
        Codec.appendText(builder, buffer, offset + DEFAULT_LONG_POSITION_LIMIT_OFFSET, 8);
        builder.append(", defaultShortPositionLimit=");
        Codec.appendText(builder, buffer, offset + DEFAULT_SHORT_POSITION_LIMIT_OFFSET, 8);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
