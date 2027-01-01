package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.messages.application;

import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.AppointmentStatus;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.MmType;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Codec;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Flyweight;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Message;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.TextView;

/**
 * Represents the OptionsMarketMakerSymbolAppointmentReferenceDataMessage message from the BinaryGateway protocol.
 *
 * <p>
 * Publishes appointment information for market makers for each appointed underlying symbol
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionsMarketMakerSymbolAppointmentReferenceDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Options Market Maker Symbol Appointment Reference Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 102;

    /**
     * Where {@link #transactTimeTimestamp()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 8;

    /**
     * Where {@link #nyseSymbol()} starts, from the message's start.
     */
    public static final int NYSE_SYMBOL_OFFSET = 12;

    /**
     * Where {@link #marketMaker()} starts, from the message's start.
     */
    public static final int MARKET_MAKER_OFFSET = 36;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 46;

    /**
     * Where {@link #mmType()} starts, from the message's start.
     */
    public static final int MM_TYPE_OFFSET = 50;

    /**
     * Where {@link #appointmentStatus()} starts, from the message's start.
     */
    public static final int APPOINTMENT_STATUS_OFFSET = 51;

    private final TextView nyseSymbolView = new TextView(24, (byte) ' ', false, true);

    private final TextView marketMakerView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView mpidView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionsMarketMakerSymbolAppointmentReferenceDataMessage() {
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
     * Exchange application time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTimeTimestamp() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_TIMESTAMP_OFFSET);
    }

    /**
     * Identifier of the security; both sides of a cross must match
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Pillar market data symbology
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nyseSymbol() {
        return nyseSymbolView.wrap(buffer, offset + NYSE_SYMBOL_OFFSET);
    }

    /**
     * Market maker identifier required for market maker capacity
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketMaker() {
        return marketMakerView.wrap(buffer, offset + MARKET_MAKER_OFFSET);
    }

    /**
     * Firm identifier; must match original order on cancel/replace
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Firm identifier; must match original order on cancel/replace
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Market maker role/type for the appointed symbol
     *
     * @return the value, or null when the protocol declares none for {@link #mmTypeRaw()}
     */
    public MmType mmType() {
        return MmType.get(mmTypeRaw());
    }

    /**
     * Market maker role/type for the appointed symbol
     *
     * @return the value as it was sent
     */
    public short mmTypeRaw() {
        return (short) (buffer.getByte(offset + MM_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the market maker is appointed for the underlying symbol
     *
     * @return the value, or null when the protocol declares none for {@link #appointmentStatusRaw()}
     */
    public AppointmentStatus appointmentStatus() {
        return AppointmentStatus.get(appointmentStatusRaw());
    }

    /**
     * Indicates whether the market maker is appointed for the underlying symbol
     *
     * @return the value as it was sent
     */
    public short appointmentStatusRaw() {
        return (short) (buffer.getByte(offset + APPOINTMENT_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTimeTimestamp=").append(transactTimeTimestamp());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", nyseSymbol=").append(nyseSymbol());
        builder.append(", marketMaker=").append(marketMaker());
        builder.append(", mpid=").append(mpid());
        MmType mmType = mmType();
        if (mmType == null) {
            builder.append(", mmType=").append(mmTypeRaw());
        }
        else {
            builder.append(", mmType=").append(mmType.name());
        }
        AppointmentStatus appointmentStatus = appointmentStatus();
        if (appointmentStatus == null) {
            builder.append(", appointmentStatus=").append(appointmentStatusRaw());
        }
        else {
            builder.append(", appointmentStatus=").append(appointmentStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
