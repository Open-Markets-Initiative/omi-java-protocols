package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.AcknowledgementStyle;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.ClearingFirmFilter;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.GtcOrderFilter;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.InstrumentTypeFilter;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.LockoutInstruction;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.TextView;

/**
 * Represents the MassCancelOrderMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * MassCancelOrderMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #massCancelId()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_ID_OFFSET = 0;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 20;

    /**
     * Where {@link #routingFirmId()} starts, from the message's start.
     */
    public static final int ROUTING_FIRM_ID_OFFSET = 24;

    /**
     * Where {@link #riskRoot()} starts, from the message's start.
     */
    public static final int RISK_ROOT_OFFSET = 28;

    /**
     * Where {@link #clearingFirmFilter()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_FILTER_OFFSET = 34;

    /**
     * Where {@link #acknowledgementStyle()} starts, from the message's start.
     */
    public static final int ACKNOWLEDGEMENT_STYLE_OFFSET = 35;

    /**
     * Where {@link #lockoutInstruction()} starts, from the message's start.
     */
    public static final int LOCKOUT_INSTRUCTION_OFFSET = 36;

    /**
     * Where {@link #instrumentTypeFilter()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_FILTER_OFFSET = 37;

    /**
     * Where {@link #gtcOrderFilter()} starts, from the message's start.
     */
    public static final int GTC_ORDER_FILTER_OFFSET = 38;

    /**
     * Where {@link #instructionDetails()} starts, from the message's start.
     */
    public static final int INSTRUCTION_DETAILS_OFFSET = 39;

    /**
     * Where {@link #sendTime()} starts, from the message's start.
     */
    public static final int SEND_TIME_OFFSET = 42;

    /**
     * Where {@link #scratchPad()} starts, from the message's start.
     */
    public static final int SCRATCH_PAD_OFFSET = 50;

    private final TextView massCancelIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView routingFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView riskRootView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView instructionDetailsView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelOrderMessage() {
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
     * If the populated value ends in a space the message will be rejected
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
     * Used to optionally convey the routing firm of the order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView routingFirmId() {
        return routingFirmIdView.wrap(buffer, offset + ROUTING_FIRM_ID_OFFSET);
    }

    /**
     * Used to optionally convey the routing firm of the order
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long routingFirmIdRaw() {
        return (Codec.getIntBE(buffer, offset + ROUTING_FIRM_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * The underlying symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView riskRoot() {
        return riskRootView.wrap(buffer, offset + RISK_ROOT_OFFSET);
    }

    /**
     * The underlying symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long riskRootRaw() {
        return Codec.getUnsigned6BE(buffer, offset + RISK_ROOT_OFFSET);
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
     * Instruction Details
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instructionDetails() {
        return instructionDetailsView.wrap(buffer, offset + INSTRUCTION_DETAILS_OFFSET);
    }

    /**
     * Instruction Details
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instructionDetailsRaw() {
        return Codec.getUnsigned3BE(buffer, offset + INSTRUCTION_DETAILS_OFFSET);
    }

    /**
     * GMT timestamp when the mass cancel or purge was sent by the Market Maker to the Exchange
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendTime() {
        return Codec.getLongLE(buffer, offset + SEND_TIME_OFFSET);
    }

    /**
     * Field ignored by Cboe (any value is accepted)
     *
     * @return the value
     */
    public int scratchPad() {
        return Codec.getShortLE(buffer, offset + SCRATCH_PAD_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("massCancelId=").append(massCancelId());
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", routingFirmId=").append(routingFirmId());
        builder.append(", riskRoot=").append(riskRoot());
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
        builder.append(", instructionDetails=").append(instructionDetails());
        builder.append(", sendTime=").append(sendTime());
        builder.append(", scratchPad=").append(scratchPad());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
