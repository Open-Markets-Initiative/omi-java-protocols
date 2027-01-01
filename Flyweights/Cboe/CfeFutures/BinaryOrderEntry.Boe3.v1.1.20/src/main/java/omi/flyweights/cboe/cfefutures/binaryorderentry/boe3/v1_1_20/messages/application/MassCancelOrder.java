package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.messages.application;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.enums.AcknowledgementStyle;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.enums.ClearingFirmFilter;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.enums.GtcOrderFilter;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.enums.InstrumentTypeFilter;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.enums.LockoutInstruction;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.enums.ManualOrderIndicator;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.enums.SecurityType;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.types.Codec;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.types.Flyweight;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.types.Message;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.types.TextView;

/**
 * Represents the MassCancelOrder message from the BinaryOrderEntry protocol.
 *
 * <p>
 * A Mass Cancel Order message is a request to cancel a group of orders or quotes
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelOrder extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Order";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 65;

    /**
     * Where {@link #massCancelId()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_ID_OFFSET = 0;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 20;

    /**
     * Where {@link #productName()} starts, from the message's start.
     */
    public static final int PRODUCT_NAME_OFFSET = 24;

    /**
     * Where {@link #clearingFirmFilter()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_FILTER_OFFSET = 30;

    /**
     * Where {@link #acknowledgementStyle()} starts, from the message's start.
     */
    public static final int ACKNOWLEDGEMENT_STYLE_OFFSET = 31;

    /**
     * Where {@link #lockoutInstruction()} starts, from the message's start.
     */
    public static final int LOCKOUT_INSTRUCTION_OFFSET = 32;

    /**
     * Where {@link #instrumentTypeFilter()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_FILTER_OFFSET = 33;

    /**
     * Where {@link #gtcOrderFilter()} starts, from the message's start.
     */
    public static final int GTC_ORDER_FILTER_OFFSET = 34;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 35;

    /**
     * Where {@link #instructionDetails()} starts, from the message's start.
     */
    public static final int INSTRUCTION_DETAILS_OFFSET = 36;

    /**
     * Where {@link #manualOrderIndicator()} starts, from the message's start.
     */
    public static final int MANUAL_ORDER_INDICATOR_OFFSET = 46;

    /**
     * Where {@link #oeoId()} starts, from the message's start.
     */
    public static final int OEO_ID_OFFSET = 47;

    private final TextView massCancelIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView productNameView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView instructionDetailsView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView oeoIdView = new TextView(18, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelOrder() {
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
     * User-defined identifier of the mass cancel or purge request
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView massCancelId() {
        return massCancelIdView.wrap(buffer, offset + MASS_CANCEL_ID_OFFSET);
    }

    /**
     * EFID that will clear the trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * EFID that will clear the trade
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_FIRM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Used to specify product class (e
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productName() {
        return productNameView.wrap(buffer, offset + PRODUCT_NAME_OFFSET);
    }

    /**
     * Used to specify product class (e
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long productNameRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PRODUCT_NAME_OFFSET);
    }

    /**
     * Clearing firm filter
     *
     * @return the value, or null when the protocol declares none for {@link #clearingFirmFilterRaw()}
     */
    public ClearingFirmFilter clearingFirmFilter() {
        return ClearingFirmFilter.get(clearingFirmFilterRaw());
    }

    /**
     * Clearing firm filter
     *
     * @return the value as it was sent
     */
    public char clearingFirmFilterRaw() {
        return (char) (buffer.getByte(offset + CLEARING_FIRM_FILTER_OFFSET) & 0xFF);
    }

    /**
     * Acknowledgement Style
     *
     * @return the value, or null when the protocol declares none for {@link #acknowledgementStyleRaw()}
     */
    public AcknowledgementStyle acknowledgementStyle() {
        return AcknowledgementStyle.get(acknowledgementStyleRaw());
    }

    /**
     * Acknowledgement Style
     *
     * @return the value as it was sent
     */
    public char acknowledgementStyleRaw() {
        return (char) (buffer.getByte(offset + ACKNOWLEDGEMENT_STYLE_OFFSET) & 0xFF);
    }

    /**
     * Lockout Instruction
     *
     * @return the value, or null when the protocol declares none for {@link #lockoutInstructionRaw()}
     */
    public LockoutInstruction lockoutInstruction() {
        return LockoutInstruction.get(lockoutInstructionRaw());
    }

    /**
     * Lockout Instruction
     *
     * @return the value as it was sent
     */
    public char lockoutInstructionRaw() {
        return (char) (buffer.getByte(offset + LOCKOUT_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Instrument type filter
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTypeFilterRaw()}
     */
    public InstrumentTypeFilter instrumentTypeFilter() {
        return InstrumentTypeFilter.get(instrumentTypeFilterRaw());
    }

    /**
     * Instrument type filter
     *
     * @return the value as it was sent
     */
    public char instrumentTypeFilterRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TYPE_FILTER_OFFSET) & 0xFF);
    }

    /**
     * Gtc Order Filter
     *
     * @return the value, or null when the protocol declares none for {@link #gtcOrderFilterRaw()}
     */
    public GtcOrderFilter gtcOrderFilter() {
        return GtcOrderFilter.get(gtcOrderFilterRaw());
    }

    /**
     * Gtc Order Filter
     *
     * @return the value as it was sent
     */
    public char gtcOrderFilterRaw() {
        return (char) (buffer.getByte(offset + GTC_ORDER_FILTER_OFFSET) & 0xFF);
    }

    /**
     * 6th character: Security Type
     *
     * @return the value, or null when the protocol declares none for {@link #securityTypeRaw()}
     */
    public SecurityType securityType() {
        return SecurityType.get(securityTypeRaw());
    }

    /**
     * 6th character: Security Type
     *
     * @return the value as it was sent
     */
    public char securityTypeRaw() {
        return (char) (buffer.getByte(offset + SECURITY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Gtc Order Filter
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instructionDetails() {
        return instructionDetailsView.wrap(buffer, offset + INSTRUCTION_DETAILS_OFFSET);
    }

    /**
     * Y=Manual order entry N =Automated order entry
     *
     * @return the value, or null when the protocol declares none for {@link #manualOrderIndicatorRaw()}
     */
    public ManualOrderIndicator manualOrderIndicator() {
        return ManualOrderIndicator.get(manualOrderIndicatorRaw());
    }

    /**
     * Y=Manual order entry N =Automated order entry
     *
     * @return the value as it was sent
     */
    public char manualOrderIndicatorRaw() {
        return (char) (buffer.getByte(offset + MANUAL_ORDER_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Identifies the Order Entry Operator responsible for this message
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView oeoId() {
        return oeoIdView.wrap(buffer, offset + OEO_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("massCancelId=").append(massCancelId());
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", productName=").append(productName());
        ClearingFirmFilter clearingFirmFilter = clearingFirmFilter();
        if (clearingFirmFilter == null) {
            builder.append(", clearingFirmFilter=").append(clearingFirmFilterRaw());
        }
        else {
            builder.append(", clearingFirmFilter=").append(clearingFirmFilter.name());
        }
        AcknowledgementStyle acknowledgementStyle = acknowledgementStyle();
        if (acknowledgementStyle == null) {
            builder.append(", acknowledgementStyle=").append(acknowledgementStyleRaw());
        }
        else {
            builder.append(", acknowledgementStyle=").append(acknowledgementStyle.name());
        }
        LockoutInstruction lockoutInstruction = lockoutInstruction();
        if (lockoutInstruction == null) {
            builder.append(", lockoutInstruction=").append(lockoutInstructionRaw());
        }
        else {
            builder.append(", lockoutInstruction=").append(lockoutInstruction.name());
        }
        InstrumentTypeFilter instrumentTypeFilter = instrumentTypeFilter();
        if (instrumentTypeFilter == null) {
            builder.append(", instrumentTypeFilter=").append(instrumentTypeFilterRaw());
        }
        else {
            builder.append(", instrumentTypeFilter=").append(instrumentTypeFilter.name());
        }
        GtcOrderFilter gtcOrderFilter = gtcOrderFilter();
        if (gtcOrderFilter == null) {
            builder.append(", gtcOrderFilter=").append(gtcOrderFilterRaw());
        }
        else {
            builder.append(", gtcOrderFilter=").append(gtcOrderFilter.name());
        }
        SecurityType securityType = securityType();
        if (securityType == null) {
            builder.append(", securityType=").append(securityTypeRaw());
        }
        else {
            builder.append(", securityType=").append(securityType.name());
        }
        builder.append(", instructionDetails=").append(instructionDetails());
        ManualOrderIndicator manualOrderIndicator = manualOrderIndicator();
        if (manualOrderIndicator == null) {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicatorRaw());
        }
        else {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicator.name());
        }
        builder.append(", oeoId=").append(oeoId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
