package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.AccountType;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.HedgeSpec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.OpenClose;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Codec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Flyweight;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.TextView;

/**
 * Represents the BulkQuoteData message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BulkQuoteData extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bulk Quote Data";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 174;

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
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 22;

    /**
     * Where {@link #clearingInstruction()} starts, from the message's start.
     */
    public static final int CLEARING_INSTRUCTION_OFFSET = 24;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 36;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 37;

    /**
     * Where {@link #hedgeSpec()} starts, from the message's start.
     */
    public static final int HEDGE_SPEC_OFFSET = 38;

    /**
     * Where {@link #memo()} starts, from the message's start.
     */
    public static final int MEMO_OFFSET = 44;

    /**
     * Where {@link #maximumNumberTrades()} starts, from the message's start.
     */
    public static final int MAXIMUM_NUMBER_TRADES_OFFSET = 94;

    /**
     * Where {@link #minimumVolume()} starts, from the message's start.
     */
    public static final int MINIMUM_VOLUME_OFFSET = 96;

    /**
     * Where {@link #calculationTimeInterval()} starts, from the message's start.
     */
    public static final int CALCULATION_TIME_INTERVAL_OFFSET = 106;

    /**
     * Where {@link #maximumTotalVolume()} starts, from the message's start.
     */
    public static final int MAXIMUM_TOTAL_VOLUME_OFFSET = 114;

    /**
     * Where {@link #maximumTotalValue()} starts, from the message's start.
     */
    public static final int MAXIMUM_TOTAL_VALUE_OFFSET = 122;

    /**
     * Where {@link #deltaMaximumVolume()} starts, from the message's start.
     */
    public static final int DELTA_MAXIMUM_VOLUME_OFFSET = 130;

    /**
     * Where {@link #deltaMaximumValue()} starts, from the message's start.
     */
    public static final int DELTA_MAXIMUM_VALUE_OFFSET = 138;

    /**
     * Where {@link #antiWashId()} starts, from the message's start.
     */
    public static final int ANTI_WASH_ID_OFFSET = 146;

    private final TextView traderIdView = new TextView(8, (byte) '0', true, false);

    private final TextView groupView = new TextView(2, (byte) '0', true, false);

    private final TextView clearingInstructionView = new TextView(12, (byte) '0', true, false);

    private final TextView memoView = new TextView(50, (byte) ' ', false, true);

    private final TextView antiWashIdView = new TextView(8, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BulkQuoteData() {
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
     * Client account number
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingInstruction() {
        return clearingInstructionView.wrap(buffer, offset + CLEARING_INSTRUCTION_OFFSET);
    }

    /**
     * Identifies the type of account: 1 = Customer 2 = House 4 = Pro 5 = Non Client D = Non Client Shareholder H = Customer Shareholder I = Customer Insider L = Pro Shareholder N = House Insider O = House Shareholder R = Non Client Insider S = Pro Insider A combination of the above values without a comma may be used, but only within the GZ: User Global Cancellation message (see AccountType List below).
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * Identifies the type of account: 1 = Customer 2 = House 4 = Pro 5 = Non Client D = Non Client Shareholder H = Customer Shareholder I = Customer Insider L = Pro Shareholder N = House Insider O = House Shareholder R = Non Client Insider S = Pro Insider A combination of the above values without a comma may be used, but only within the GZ: User Global Cancellation message (see AccountType List below).
     *
     * @return the value as it was sent
     */
    public char accountTypeRaw() {
        return (char) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates how the Participant's position will be handled by the clearing system:
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Indicates how the Participant's position will be handled by the clearing system:
     *
     * @return the value as it was sent
     */
    public char openCloseRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * • H = Hedger • S = Speculator
     *
     * @return the value, or null when the protocol declares none for {@link #hedgeSpecRaw()}
     */
    public HedgeSpec hedgeSpec() {
        return HedgeSpec.get(hedgeSpecRaw());
    }

    /**
     * • H = Hedger • S = Speculator
     *
     * @return the value as it was sent
     */
    public char hedgeSpecRaw() {
        return (char) (buffer.getByte(offset + HEDGE_SPEC_OFFSET) & 0xFF);
    }

    /**
     * Free text zone, which can be used to transmit additional information for processing. No validations are carried out on this field.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memo() {
        return memoView.wrap(buffer, offset + MEMO_OFFSET);
    }

    /**
     * Stated inline as Numeric (2)
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long maximumNumberTrades() {
        return Codec.getDigits(buffer, offset + MAXIMUM_NUMBER_TRADES_OFFSET, 2);
    }

    /**
     * Number of contracts or shares
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long minimumVolume() {
        return Codec.getDigits(buffer, offset + MINIMUM_VOLUME_OFFSET, 8);
    }

    /**
     * Stated inline as Numeric (8)
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long calculationTimeInterval() {
        return Codec.getDigits(buffer, offset + CALCULATION_TIME_INTERVAL_OFFSET, 8);
    }

    /**
     * Number of contracts or shares
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long maximumTotalVolume() {
        return Codec.getDigits(buffer, offset + MAXIMUM_TOTAL_VOLUME_OFFSET, 8);
    }

    /**
     * Stated inline as Numeric (8)
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long maximumTotalValue() {
        return Codec.getDigits(buffer, offset + MAXIMUM_TOTAL_VALUE_OFFSET, 8);
    }

    /**
     * Number of contracts or shares
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long deltaMaximumVolume() {
        return Codec.getDigits(buffer, offset + DELTA_MAXIMUM_VOLUME_OFFSET, 8);
    }

    /**
     * Stated inline as Numeric (8)
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long deltaMaximumValue() {
        return Codec.getDigits(buffer, offset + DELTA_MAXIMUM_VALUE_OFFSET, 8);
    }

    /**
     * Anti-Wash ID for the Wash Trade Protection. Note: This field cannot be empty if the AntiWashInstruction is set to a value.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView antiWashId() {
        return antiWashIdView.wrap(buffer, offset + ANTI_WASH_ID_OFFSET);
    }

    /**
     * Anti-Wash ID for the Wash Trade Protection. Note: This field cannot be empty if the AntiWashInstruction is set to a value.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long antiWashIdRaw() {
        return Codec.getLongBE(buffer, offset + ANTI_WASH_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userTimestampLocalHhmmss=");
        Codec.appendText(builder, buffer, offset + USER_TIMESTAMP_LOCAL_HHMMSS_OFFSET, 6);
        builder.append(", traderId=").append(traderId());
        builder.append(", userSequenceId=");
        Codec.appendText(builder, buffer, offset + USER_SEQUENCE_ID_OFFSET, 8);
        builder.append(", group=").append(group());
        builder.append(", clearingInstruction=").append(clearingInstruction());
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        OpenClose openClose = openClose();
        if (openClose == null) {
            builder.append(", openClose=").append(openCloseRaw());
        }
        else {
            builder.append(", openClose=").append(openClose.name());
        }
        HedgeSpec hedgeSpec = hedgeSpec();
        if (hedgeSpec == null) {
            builder.append(", hedgeSpec=").append(hedgeSpecRaw());
        }
        else {
            builder.append(", hedgeSpec=").append(hedgeSpec.name());
        }
        builder.append(", memo=").append(memo());
        builder.append(", maximumNumberTrades=");
        Codec.appendText(builder, buffer, offset + MAXIMUM_NUMBER_TRADES_OFFSET, 2);
        builder.append(", minimumVolume=");
        Codec.appendText(builder, buffer, offset + MINIMUM_VOLUME_OFFSET, 8);
        builder.append(", calculationTimeInterval=");
        Codec.appendText(builder, buffer, offset + CALCULATION_TIME_INTERVAL_OFFSET, 8);
        builder.append(", maximumTotalVolume=");
        Codec.appendText(builder, buffer, offset + MAXIMUM_TOTAL_VOLUME_OFFSET, 8);
        builder.append(", maximumTotalValue=");
        Codec.appendText(builder, buffer, offset + MAXIMUM_TOTAL_VALUE_OFFSET, 8);
        builder.append(", deltaMaximumVolume=");
        Codec.appendText(builder, buffer, offset + DELTA_MAXIMUM_VOLUME_OFFSET, 8);
        builder.append(", deltaMaximumValue=");
        Codec.appendText(builder, buffer, offset + DELTA_MAXIMUM_VALUE_OFFSET, 8);
        builder.append(", antiWashId=").append(antiWashId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
