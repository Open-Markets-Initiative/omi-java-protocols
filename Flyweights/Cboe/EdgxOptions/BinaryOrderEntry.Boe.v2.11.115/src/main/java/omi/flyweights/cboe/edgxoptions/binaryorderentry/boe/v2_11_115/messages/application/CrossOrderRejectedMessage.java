package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.AttributedQuote;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Compression;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.CrossPrioritization;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.CrossType;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.ExecInst;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.OrderRejectReason;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.PutOrCall;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Subreason;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.TextView;

/**
 * Represents the CrossOrderRejectedMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Cross Order Rejected Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CrossOrderRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cross Order Rejected Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 91;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #crossId()} starts, from the message's start.
     */
    public static final int CROSS_ID_OFFSET = 8;

    /**
     * Where {@link #orderRejectReason()} starts, from the message's start.
     */
    public static final int ORDER_REJECT_REASON_OFFSET = 28;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 29;

    /**
     * Where {@link #numberOfReturnBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RETURN_BITFIELDS_OFFSET = 90;

    /**
     * Where {@link #crossOrderRejectedReturnBitfield1()} starts, from the message's start.
     */
    public static final int CROSS_ORDER_REJECTED_RETURN_BITFIELD_1_OFFSET = 91;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    private final TextView crossIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(60, (byte) '\u0000', false, true);

    private final TextView symbolLongView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView preventMatchView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView targetPartyIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView routingFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView equityPartyIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView frequentTraderIdView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView crossInitiatorView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView crossOnBehalfOfIdView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CrossOrderRejectedMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOrderRejectedReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOrderRejectedReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOrderRejectedReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOrderRejectedReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOrderRejectedReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOrderRejectedReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOrderRejectedReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOrderRejectedReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOrderRejectedReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOrderRejectedReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOrderRejectedReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOrderRejectedReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOrderRejectedReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOrderRejectedReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOrderRejectedReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOrderRejectedReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOrderRejectedReturnBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOrderRejectedReturnBitfield18()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOrderRejectedReturnBitfield19()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOrderRejectedReturnBitfield20()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOrderRejectedReturnBitfield21()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPriceLong()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasExecInst()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSymbolLong()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderQtyLong()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPreventMatch()) {
            length += 3;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMaturityDate()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasStrikePrice()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPutOrCall()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasAttributedQuote()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTargetPartyId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossType()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossPrioritization()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasRoutingFirmId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasEquityPartyId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasFrequentTraderId()) {
            length += 6;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCompression()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossInitiator()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSubreason()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOnBehalfOfId()) {
            length += 4;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Report send time (for audit).
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Corresponds to CrossID (548) in Cboe FIX. Day-unique identifier for the cross order chosen by the client. Characters in the ASCII range 33- 126 are allowed, except for comma, semicolon, pipe, the ‘at’ symbol and double quotes.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView crossId() {
        return crossIdView.wrap(buffer, offset + CROSS_ID_OFFSET);
    }

    /**
     * Reason for an order rejection. See Order Reason Codes for a list of possible reasons.
     *
     * @return the value, or null when the protocol declares none for {@link #orderRejectReasonRaw()}
     */
    public OrderRejectReason orderRejectReason() {
        return OrderRejectReason.get(orderRejectReasonRaw());
    }

    /**
     * Reason for an order rejection. See Order Reason Codes for a list of possible reasons.
     *
     * @return the value as it was sent
     */
    public char orderRejectReasonRaw() {
        return (char) (buffer.getByte(offset + ORDER_REJECT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Human readable text with more information about the reject reason.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
    }

    /**
     * Number of bitfields that follow; the fields they gate are appended.
     *
     * @return the value
     */
    public short numberOfReturnBitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_RETURN_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #crossOrderRejectedReturnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOrderRejectedReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet CrossOrderRejected byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCrossOrderRejectedReturnBitfield1()} says it is not on the wire
     */
    public byte crossOrderRejectedReturnBitfield1() {
        if (!hasCrossOrderRejectedReturnBitfield1()) {
            throw new IllegalStateException("Cross Order Rejected Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + CROSS_ORDER_REJECTED_RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * Cross Order Rejected Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #crossOrderRejectedReturnBitfield1()}
     */
    public boolean crossOrderRejectedReturnBitfield1CrossOrderRejectedReturnBitfield1Side() {
        return (crossOrderRejectedReturnBitfield1() & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #crossOrderRejectedReturnBitfield1()}
     */
    public boolean crossOrderRejectedReturnBitfield1CrossOrderRejectedReturnBitfield1PegDifference() {
        return ((crossOrderRejectedReturnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #crossOrderRejectedReturnBitfield1()}
     */
    public boolean crossOrderRejectedReturnBitfield1CrossOrderRejectedReturnBitfield1Price() {
        return ((crossOrderRejectedReturnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #crossOrderRejectedReturnBitfield1()}
     */
    public boolean crossOrderRejectedReturnBitfield1CrossOrderRejectedReturnBitfield1ExecInst() {
        return ((crossOrderRejectedReturnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #crossOrderRejectedReturnBitfield1()}
     */
    public boolean crossOrderRejectedReturnBitfield1CrossOrderRejectedReturnBitfield1OrdType() {
        return ((crossOrderRejectedReturnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #crossOrderRejectedReturnBitfield1()}
     */
    public boolean crossOrderRejectedReturnBitfield1CrossOrderRejectedReturnBitfield1TimeInForce() {
        return ((crossOrderRejectedReturnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #crossOrderRejectedReturnBitfield1()}
     */
    public boolean crossOrderRejectedReturnBitfield1CrossOrderRejectedReturnBitfield1MinQty() {
        return ((crossOrderRejectedReturnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 1 Reserved
     *
     * @return bit 7 of {@link #crossOrderRejectedReturnBitfield1()}
     */
    public boolean crossOrderRejectedReturnBitfield1CrossOrderRejectedReturnBitfield1Reserved() {
        return ((crossOrderRejectedReturnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #crossOrderRejectedReturnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOrderRejectedReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet CrossOrderRejected byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCrossOrderRejectedReturnBitfield2()} says it is not on the wire
     */
    public byte crossOrderRejectedReturnBitfield2() {
        if (!hasCrossOrderRejectedReturnBitfield2()) {
            throw new IllegalStateException("Cross Order Rejected Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCrossOrderRejectedReturnBitfield2());
    }

    /**
     * Cross Order Rejected Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #crossOrderRejectedReturnBitfield2()}
     */
    public boolean crossOrderRejectedReturnBitfield2CrossOrderRejectedReturnBitfield2Symbol() {
        return (crossOrderRejectedReturnBitfield2() & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #crossOrderRejectedReturnBitfield2()}
     */
    public boolean crossOrderRejectedReturnBitfield2CrossOrderRejectedReturnBitfield2SymbolSfx() {
        return ((crossOrderRejectedReturnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 2 Currency
     *
     * @return bit 2 of {@link #crossOrderRejectedReturnBitfield2()}
     */
    public boolean crossOrderRejectedReturnBitfield2CrossOrderRejectedReturnBitfield2Currency() {
        return ((crossOrderRejectedReturnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #crossOrderRejectedReturnBitfield2()}
     */
    public boolean crossOrderRejectedReturnBitfield2CrossOrderRejectedReturnBitfield2IdSource() {
        return ((crossOrderRejectedReturnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #crossOrderRejectedReturnBitfield2()}
     */
    public boolean crossOrderRejectedReturnBitfield2CrossOrderRejectedReturnBitfield2SecurityId() {
        return ((crossOrderRejectedReturnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #crossOrderRejectedReturnBitfield2()}
     */
    public boolean crossOrderRejectedReturnBitfield2CrossOrderRejectedReturnBitfield2SecurityExchange() {
        return ((crossOrderRejectedReturnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #crossOrderRejectedReturnBitfield2()}
     */
    public boolean crossOrderRejectedReturnBitfield2CrossOrderRejectedReturnBitfield2Capacity() {
        return ((crossOrderRejectedReturnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 2 Contra Trader
     *
     * @return bit 7 of {@link #crossOrderRejectedReturnBitfield2()}
     */
    public boolean crossOrderRejectedReturnBitfield2CrossOrderRejectedReturnBitfield2ContraTrader() {
        return ((crossOrderRejectedReturnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCrossOrderRejectedReturnBitfield2() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossOrderRejectedReturnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOrderRejectedReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet CrossOrderRejected byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCrossOrderRejectedReturnBitfield3()} says it is not on the wire
     */
    public byte crossOrderRejectedReturnBitfield3() {
        if (!hasCrossOrderRejectedReturnBitfield3()) {
            throw new IllegalStateException("Cross Order Rejected Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCrossOrderRejectedReturnBitfield3());
    }

    /**
     * Cross Order Rejected Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #crossOrderRejectedReturnBitfield3()}
     */
    public boolean crossOrderRejectedReturnBitfield3CrossOrderRejectedReturnBitfield3Account() {
        return (crossOrderRejectedReturnBitfield3() & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #crossOrderRejectedReturnBitfield3()}
     */
    public boolean crossOrderRejectedReturnBitfield3CrossOrderRejectedReturnBitfield3ClearingFirm() {
        return ((crossOrderRejectedReturnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #crossOrderRejectedReturnBitfield3()}
     */
    public boolean crossOrderRejectedReturnBitfield3CrossOrderRejectedReturnBitfield3ClearingAccount() {
        return ((crossOrderRejectedReturnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #crossOrderRejectedReturnBitfield3()}
     */
    public boolean crossOrderRejectedReturnBitfield3CrossOrderRejectedReturnBitfield3DisplayIndicator() {
        return ((crossOrderRejectedReturnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #crossOrderRejectedReturnBitfield3()}
     */
    public boolean crossOrderRejectedReturnBitfield3CrossOrderRejectedReturnBitfield3MaxFloor() {
        return ((crossOrderRejectedReturnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #crossOrderRejectedReturnBitfield3()}
     */
    public boolean crossOrderRejectedReturnBitfield3CrossOrderRejectedReturnBitfield3DiscretionAmount() {
        return ((crossOrderRejectedReturnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #crossOrderRejectedReturnBitfield3()}
     */
    public boolean crossOrderRejectedReturnBitfield3CrossOrderRejectedReturnBitfield3OrderQty() {
        return ((crossOrderRejectedReturnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #crossOrderRejectedReturnBitfield3()}
     */
    public boolean crossOrderRejectedReturnBitfield3CrossOrderRejectedReturnBitfield3PreventMatch() {
        return ((crossOrderRejectedReturnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCrossOrderRejectedReturnBitfield3() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossOrderRejectedReturnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOrderRejectedReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet CrossOrderRejected byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCrossOrderRejectedReturnBitfield4()} says it is not on the wire
     */
    public byte crossOrderRejectedReturnBitfield4() {
        if (!hasCrossOrderRejectedReturnBitfield4()) {
            throw new IllegalStateException("Cross Order Rejected Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCrossOrderRejectedReturnBitfield4());
    }

    /**
     * Cross Order Rejected Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #crossOrderRejectedReturnBitfield4()}
     */
    public boolean crossOrderRejectedReturnBitfield4CrossOrderRejectedReturnBitfield4MaturityDate() {
        return (crossOrderRejectedReturnBitfield4() & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #crossOrderRejectedReturnBitfield4()}
     */
    public boolean crossOrderRejectedReturnBitfield4CrossOrderRejectedReturnBitfield4StrikePrice() {
        return ((crossOrderRejectedReturnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #crossOrderRejectedReturnBitfield4()}
     */
    public boolean crossOrderRejectedReturnBitfield4CrossOrderRejectedReturnBitfield4PutOrCall() {
        return ((crossOrderRejectedReturnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #crossOrderRejectedReturnBitfield4()}
     */
    public boolean crossOrderRejectedReturnBitfield4CrossOrderRejectedReturnBitfield4OpenClose() {
        return ((crossOrderRejectedReturnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #crossOrderRejectedReturnBitfield4()}
     */
    public boolean crossOrderRejectedReturnBitfield4CrossOrderRejectedReturnBitfield4ClOrdIdBatch() {
        return ((crossOrderRejectedReturnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #crossOrderRejectedReturnBitfield4()}
     */
    public boolean crossOrderRejectedReturnBitfield4CrossOrderRejectedReturnBitfield4CorrectedSize() {
        return ((crossOrderRejectedReturnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #crossOrderRejectedReturnBitfield4()}
     */
    public boolean crossOrderRejectedReturnBitfield4CrossOrderRejectedReturnBitfield4PartyId() {
        return ((crossOrderRejectedReturnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #crossOrderRejectedReturnBitfield4()}
     */
    public boolean crossOrderRejectedReturnBitfield4CrossOrderRejectedReturnBitfield4AccessFee() {
        return ((crossOrderRejectedReturnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCrossOrderRejectedReturnBitfield4() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossOrderRejectedReturnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOrderRejectedReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet CrossOrderRejected byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCrossOrderRejectedReturnBitfield5()} says it is not on the wire
     */
    public byte crossOrderRejectedReturnBitfield5() {
        if (!hasCrossOrderRejectedReturnBitfield5()) {
            throw new IllegalStateException("Cross Order Rejected Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCrossOrderRejectedReturnBitfield5());
    }

    /**
     * Cross Order Rejected Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #crossOrderRejectedReturnBitfield5()}
     */
    public boolean crossOrderRejectedReturnBitfield5CrossOrderRejectedReturnBitfield5OrigClOrdId() {
        return (crossOrderRejectedReturnBitfield5() & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #crossOrderRejectedReturnBitfield5()}
     */
    public boolean crossOrderRejectedReturnBitfield5CrossOrderRejectedReturnBitfield5LeavesQty() {
        return ((crossOrderRejectedReturnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #crossOrderRejectedReturnBitfield5()}
     */
    public boolean crossOrderRejectedReturnBitfield5CrossOrderRejectedReturnBitfield5LastShares() {
        return ((crossOrderRejectedReturnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 5 Last Px
     *
     * @return bit 3 of {@link #crossOrderRejectedReturnBitfield5()}
     */
    public boolean crossOrderRejectedReturnBitfield5CrossOrderRejectedReturnBitfield5LastPx() {
        return ((crossOrderRejectedReturnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #crossOrderRejectedReturnBitfield5()}
     */
    public boolean crossOrderRejectedReturnBitfield5CrossOrderRejectedReturnBitfield5DisplayPrice() {
        return ((crossOrderRejectedReturnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #crossOrderRejectedReturnBitfield5()}
     */
    public boolean crossOrderRejectedReturnBitfield5CrossOrderRejectedReturnBitfield5WorkingPrice() {
        return ((crossOrderRejectedReturnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #crossOrderRejectedReturnBitfield5()}
     */
    public boolean crossOrderRejectedReturnBitfield5CrossOrderRejectedReturnBitfield5BaseLiquidityIndicator() {
        return ((crossOrderRejectedReturnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #crossOrderRejectedReturnBitfield5()}
     */
    public boolean crossOrderRejectedReturnBitfield5CrossOrderRejectedReturnBitfield5ExpireTime() {
        return ((crossOrderRejectedReturnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCrossOrderRejectedReturnBitfield5() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossOrderRejectedReturnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOrderRejectedReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet CrossOrderRejected byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCrossOrderRejectedReturnBitfield6()} says it is not on the wire
     */
    public byte crossOrderRejectedReturnBitfield6() {
        if (!hasCrossOrderRejectedReturnBitfield6()) {
            throw new IllegalStateException("Cross Order Rejected Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCrossOrderRejectedReturnBitfield6());
    }

    /**
     * Cross Order Rejected Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #crossOrderRejectedReturnBitfield6()}
     */
    public boolean crossOrderRejectedReturnBitfield6CrossOrderRejectedReturnBitfield6SecondaryOrderId() {
        return (crossOrderRejectedReturnBitfield6() & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #crossOrderRejectedReturnBitfield6()}
     */
    public boolean crossOrderRejectedReturnBitfield6CrossOrderRejectedReturnBitfield6Ccp() {
        return ((crossOrderRejectedReturnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #crossOrderRejectedReturnBitfield6()}
     */
    public boolean crossOrderRejectedReturnBitfield6CrossOrderRejectedReturnBitfield6ContraCapacity() {
        return ((crossOrderRejectedReturnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 6 Attributed Quote
     *
     * @return bit 3 of {@link #crossOrderRejectedReturnBitfield6()}
     */
    public boolean crossOrderRejectedReturnBitfield6CrossOrderRejectedReturnBitfield6AttributedQuote() {
        return ((crossOrderRejectedReturnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #crossOrderRejectedReturnBitfield6()}
     */
    public boolean crossOrderRejectedReturnBitfield6CrossOrderRejectedReturnBitfield6ExtExecInst() {
        return ((crossOrderRejectedReturnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #crossOrderRejectedReturnBitfield6()}
     */
    public boolean crossOrderRejectedReturnBitfield6CrossOrderRejectedReturnBitfield6BulkOrderIds() {
        return ((crossOrderRejectedReturnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #crossOrderRejectedReturnBitfield6()}
     */
    public boolean crossOrderRejectedReturnBitfield6CrossOrderRejectedReturnBitfield6BulkRejectReasons() {
        return ((crossOrderRejectedReturnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #crossOrderRejectedReturnBitfield6()}
     */
    public boolean crossOrderRejectedReturnBitfield6CrossOrderRejectedReturnBitfield6PartyRole() {
        return ((crossOrderRejectedReturnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCrossOrderRejectedReturnBitfield6() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossOrderRejectedReturnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOrderRejectedReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet CrossOrderRejected byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCrossOrderRejectedReturnBitfield7()} says it is not on the wire
     */
    public byte crossOrderRejectedReturnBitfield7() {
        if (!hasCrossOrderRejectedReturnBitfield7()) {
            throw new IllegalStateException("Cross Order Rejected Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCrossOrderRejectedReturnBitfield7());
    }

    /**
     * Cross Order Rejected Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #crossOrderRejectedReturnBitfield7()}
     */
    public boolean crossOrderRejectedReturnBitfield7CrossOrderRejectedReturnBitfield7SubLiquidityIndicator() {
        return (crossOrderRejectedReturnBitfield7() & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #crossOrderRejectedReturnBitfield7()}
     */
    public boolean crossOrderRejectedReturnBitfield7CrossOrderRejectedReturnBitfield7TradeReportTypeReturn() {
        return ((crossOrderRejectedReturnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #crossOrderRejectedReturnBitfield7()}
     */
    public boolean crossOrderRejectedReturnBitfield7CrossOrderRejectedReturnBitfield7TradePublishIndReturn() {
        return ((crossOrderRejectedReturnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 7 Text
     *
     * @return bit 3 of {@link #crossOrderRejectedReturnBitfield7()}
     */
    public boolean crossOrderRejectedReturnBitfield7CrossOrderRejectedReturnBitfield7Text() {
        return ((crossOrderRejectedReturnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 7 Bid
     *
     * @return bit 4 of {@link #crossOrderRejectedReturnBitfield7()}
     */
    public boolean crossOrderRejectedReturnBitfield7CrossOrderRejectedReturnBitfield7Bid() {
        return ((crossOrderRejectedReturnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 7 Offer
     *
     * @return bit 5 of {@link #crossOrderRejectedReturnBitfield7()}
     */
    public boolean crossOrderRejectedReturnBitfield7CrossOrderRejectedReturnBitfield7Offer() {
        return ((crossOrderRejectedReturnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #crossOrderRejectedReturnBitfield7()}
     */
    public boolean crossOrderRejectedReturnBitfield7CrossOrderRejectedReturnBitfield7LargeSize() {
        return ((crossOrderRejectedReturnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #crossOrderRejectedReturnBitfield7()}
     */
    public boolean crossOrderRejectedReturnBitfield7CrossOrderRejectedReturnBitfield7LastMkt() {
        return ((crossOrderRejectedReturnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCrossOrderRejectedReturnBitfield7() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossOrderRejectedReturnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOrderRejectedReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet CrossOrderRejected byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCrossOrderRejectedReturnBitfield8()} says it is not on the wire
     */
    public byte crossOrderRejectedReturnBitfield8() {
        if (!hasCrossOrderRejectedReturnBitfield8()) {
            throw new IllegalStateException("Cross Order Rejected Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCrossOrderRejectedReturnBitfield8());
    }

    /**
     * Cross Order Rejected Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #crossOrderRejectedReturnBitfield8()}
     */
    public boolean crossOrderRejectedReturnBitfield8CrossOrderRejectedReturnBitfield8FeeCode() {
        return (crossOrderRejectedReturnBitfield8() & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #crossOrderRejectedReturnBitfield8()}
     */
    public boolean crossOrderRejectedReturnBitfield8CrossOrderRejectedReturnBitfield8EchoText() {
        return ((crossOrderRejectedReturnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #crossOrderRejectedReturnBitfield8()}
     */
    public boolean crossOrderRejectedReturnBitfield8CrossOrderRejectedReturnBitfield8StopPx() {
        return ((crossOrderRejectedReturnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #crossOrderRejectedReturnBitfield8()}
     */
    public boolean crossOrderRejectedReturnBitfield8CrossOrderRejectedReturnBitfield8RoutingInst() {
        return ((crossOrderRejectedReturnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #crossOrderRejectedReturnBitfield8()}
     */
    public boolean crossOrderRejectedReturnBitfield8CrossOrderRejectedReturnBitfield8RoutStrategy() {
        return ((crossOrderRejectedReturnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #crossOrderRejectedReturnBitfield8()}
     */
    public boolean crossOrderRejectedReturnBitfield8CrossOrderRejectedReturnBitfield8RouteDeliveryMethod() {
        return ((crossOrderRejectedReturnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #crossOrderRejectedReturnBitfield8()}
     */
    public boolean crossOrderRejectedReturnBitfield8CrossOrderRejectedReturnBitfield8ExDestination() {
        return ((crossOrderRejectedReturnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #crossOrderRejectedReturnBitfield8()}
     */
    public boolean crossOrderRejectedReturnBitfield8CrossOrderRejectedReturnBitfield8TradeReportRefId() {
        return ((crossOrderRejectedReturnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCrossOrderRejectedReturnBitfield8() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossOrderRejectedReturnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOrderRejectedReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet CrossOrderRejected byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCrossOrderRejectedReturnBitfield9()} says it is not on the wire
     */
    public byte crossOrderRejectedReturnBitfield9() {
        if (!hasCrossOrderRejectedReturnBitfield9()) {
            throw new IllegalStateException("Cross Order Rejected Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCrossOrderRejectedReturnBitfield9());
    }

    /**
     * Cross Order Rejected Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #crossOrderRejectedReturnBitfield9()}
     */
    public boolean crossOrderRejectedReturnBitfield9CrossOrderRejectedReturnBitfield9MarketingFeeCode() {
        return (crossOrderRejectedReturnBitfield9() & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #crossOrderRejectedReturnBitfield9()}
     */
    public boolean crossOrderRejectedReturnBitfield9CrossOrderRejectedReturnBitfield9TargetPartyId() {
        return ((crossOrderRejectedReturnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #crossOrderRejectedReturnBitfield9()}
     */
    public boolean crossOrderRejectedReturnBitfield9CrossOrderRejectedReturnBitfield9AuctionId() {
        return ((crossOrderRejectedReturnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #crossOrderRejectedReturnBitfield9()}
     */
    public boolean crossOrderRejectedReturnBitfield9CrossOrderRejectedReturnBitfield9OrderCategory() {
        return ((crossOrderRejectedReturnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #crossOrderRejectedReturnBitfield9()}
     */
    public boolean crossOrderRejectedReturnBitfield9CrossOrderRejectedReturnBitfield9LiquidityProvision() {
        return ((crossOrderRejectedReturnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #crossOrderRejectedReturnBitfield9()}
     */
    public boolean crossOrderRejectedReturnBitfield9CrossOrderRejectedReturnBitfield9CmtaNumber() {
        return ((crossOrderRejectedReturnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #crossOrderRejectedReturnBitfield9()}
     */
    public boolean crossOrderRejectedReturnBitfield9CrossOrderRejectedReturnBitfield9CrossType() {
        return ((crossOrderRejectedReturnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #crossOrderRejectedReturnBitfield9()}
     */
    public boolean crossOrderRejectedReturnBitfield9CrossOrderRejectedReturnBitfield9CrossPrioritization() {
        return ((crossOrderRejectedReturnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCrossOrderRejectedReturnBitfield9() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossOrderRejectedReturnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOrderRejectedReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet CrossOrderRejected byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCrossOrderRejectedReturnBitfield10()} says it is not on the wire
     */
    public byte crossOrderRejectedReturnBitfield10() {
        if (!hasCrossOrderRejectedReturnBitfield10()) {
            throw new IllegalStateException("Cross Order Rejected Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCrossOrderRejectedReturnBitfield10());
    }

    /**
     * Cross Order Rejected Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #crossOrderRejectedReturnBitfield10()}
     */
    public boolean crossOrderRejectedReturnBitfield10CrossOrderRejectedReturnBitfield10CrossId() {
        return (crossOrderRejectedReturnBitfield10() & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #crossOrderRejectedReturnBitfield10()}
     */
    public boolean crossOrderRejectedReturnBitfield10CrossOrderRejectedReturnBitfield10AllocQty() {
        return ((crossOrderRejectedReturnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #crossOrderRejectedReturnBitfield10()}
     */
    public boolean crossOrderRejectedReturnBitfield10CrossOrderRejectedReturnBitfield10GiveUpFirmId() {
        return ((crossOrderRejectedReturnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 10 Routing Firm Id
     *
     * @return bit 3 of {@link #crossOrderRejectedReturnBitfield10()}
     */
    public boolean crossOrderRejectedReturnBitfield10CrossOrderRejectedReturnBitfield10RoutingFirmId() {
        return ((crossOrderRejectedReturnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #crossOrderRejectedReturnBitfield10()}
     */
    public boolean crossOrderRejectedReturnBitfield10CrossOrderRejectedReturnBitfield10WaiverType() {
        return ((crossOrderRejectedReturnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #crossOrderRejectedReturnBitfield10()}
     */
    public boolean crossOrderRejectedReturnBitfield10CrossOrderRejectedReturnBitfield10CrossExclusionIndicator() {
        return ((crossOrderRejectedReturnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #crossOrderRejectedReturnBitfield10()}
     */
    public boolean crossOrderRejectedReturnBitfield10CrossOrderRejectedReturnBitfield10PriceFormation() {
        return ((crossOrderRejectedReturnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #crossOrderRejectedReturnBitfield10()}
     */
    public boolean crossOrderRejectedReturnBitfield10CrossOrderRejectedReturnBitfield10ClientQualifiedRole() {
        return ((crossOrderRejectedReturnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCrossOrderRejectedReturnBitfield10() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossOrderRejectedReturnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOrderRejectedReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet CrossOrderRejected byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCrossOrderRejectedReturnBitfield11()} says it is not on the wire
     */
    public byte crossOrderRejectedReturnBitfield11() {
        if (!hasCrossOrderRejectedReturnBitfield11()) {
            throw new IllegalStateException("Cross Order Rejected Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCrossOrderRejectedReturnBitfield11());
    }

    /**
     * Cross Order Rejected Return Bitfield 11 Client Id Attr
     *
     * @return bit 0 of {@link #crossOrderRejectedReturnBitfield11()}
     */
    public boolean crossOrderRejectedReturnBitfield11CrossOrderRejectedReturnBitfield11ClientIdAttr() {
        return (crossOrderRejectedReturnBitfield11() & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #crossOrderRejectedReturnBitfield11()}
     */
    public boolean crossOrderRejectedReturnBitfield11CrossOrderRejectedReturnBitfield11InvestorId() {
        return ((crossOrderRejectedReturnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #crossOrderRejectedReturnBitfield11()}
     */
    public boolean crossOrderRejectedReturnBitfield11CrossOrderRejectedReturnBitfield11ExecutorId() {
        return ((crossOrderRejectedReturnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #crossOrderRejectedReturnBitfield11()}
     */
    public boolean crossOrderRejectedReturnBitfield11CrossOrderRejectedReturnBitfield11OrderOrigination() {
        return ((crossOrderRejectedReturnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 11 Algo
     *
     * @return bit 4 of {@link #crossOrderRejectedReturnBitfield11()}
     */
    public boolean crossOrderRejectedReturnBitfield11CrossOrderRejectedReturnBitfield11Algo() {
        return ((crossOrderRejectedReturnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #crossOrderRejectedReturnBitfield11()}
     */
    public boolean crossOrderRejectedReturnBitfield11CrossOrderRejectedReturnBitfield11DeferralReason() {
        return ((crossOrderRejectedReturnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #crossOrderRejectedReturnBitfield11()}
     */
    public boolean crossOrderRejectedReturnBitfield11CrossOrderRejectedReturnBitfield11InvestorQualifiedRole() {
        return ((crossOrderRejectedReturnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #crossOrderRejectedReturnBitfield11()}
     */
    public boolean crossOrderRejectedReturnBitfield11CrossOrderRejectedReturnBitfield11ExecutorQualifiedRole() {
        return ((crossOrderRejectedReturnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCrossOrderRejectedReturnBitfield11() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossOrderRejectedReturnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOrderRejectedReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet CrossOrderRejected byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCrossOrderRejectedReturnBitfield12()} says it is not on the wire
     */
    public byte crossOrderRejectedReturnBitfield12() {
        if (!hasCrossOrderRejectedReturnBitfield12()) {
            throw new IllegalStateException("Cross Order Rejected Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCrossOrderRejectedReturnBitfield12());
    }

    /**
     * Cross Order Rejected Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #crossOrderRejectedReturnBitfield12()}
     */
    public boolean crossOrderRejectedReturnBitfield12CrossOrderRejectedReturnBitfield12CtiCode() {
        return (crossOrderRejectedReturnBitfield12() & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #crossOrderRejectedReturnBitfield12()}
     */
    public boolean crossOrderRejectedReturnBitfield12CrossOrderRejectedReturnBitfield12ManualOrderIndicator() {
        return ((crossOrderRejectedReturnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 12 Operator Id
     *
     * @return bit 2 of {@link #crossOrderRejectedReturnBitfield12()}
     */
    public boolean crossOrderRejectedReturnBitfield12CrossOrderRejectedReturnBitfield12OperatorId() {
        return ((crossOrderRejectedReturnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #crossOrderRejectedReturnBitfield12()}
     */
    public boolean crossOrderRejectedReturnBitfield12CrossOrderRejectedReturnBitfield12TradeDate() {
        return ((crossOrderRejectedReturnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #crossOrderRejectedReturnBitfield12()}
     */
    public boolean crossOrderRejectedReturnBitfield12CrossOrderRejectedReturnBitfield12ClearingPrice() {
        return ((crossOrderRejectedReturnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #crossOrderRejectedReturnBitfield12()}
     */
    public boolean crossOrderRejectedReturnBitfield12CrossOrderRejectedReturnBitfield12ClearingSize() {
        return ((crossOrderRejectedReturnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #crossOrderRejectedReturnBitfield12()}
     */
    public boolean crossOrderRejectedReturnBitfield12CrossOrderRejectedReturnBitfield12ClearingSymbol() {
        return ((crossOrderRejectedReturnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 12 Clearing Optional Data
     *
     * @return bit 7 of {@link #crossOrderRejectedReturnBitfield12()}
     */
    public boolean crossOrderRejectedReturnBitfield12CrossOrderRejectedReturnBitfield12ClearingOptionalData() {
        return ((crossOrderRejectedReturnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCrossOrderRejectedReturnBitfield12() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossOrderRejectedReturnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOrderRejectedReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet CrossOrderRejected byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCrossOrderRejectedReturnBitfield13()} says it is not on the wire
     */
    public byte crossOrderRejectedReturnBitfield13() {
        if (!hasCrossOrderRejectedReturnBitfield13()) {
            throw new IllegalStateException("Cross Order Rejected Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCrossOrderRejectedReturnBitfield13());
    }

    /**
     * Cross Order Rejected Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #crossOrderRejectedReturnBitfield13()}
     */
    public boolean crossOrderRejectedReturnBitfield13CrossOrderRejectedReturnBitfield13CumQty() {
        return (crossOrderRejectedReturnBitfield13() & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #crossOrderRejectedReturnBitfield13()}
     */
    public boolean crossOrderRejectedReturnBitfield13CrossOrderRejectedReturnBitfield13DayOrderQty() {
        return ((crossOrderRejectedReturnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #crossOrderRejectedReturnBitfield13()}
     */
    public boolean crossOrderRejectedReturnBitfield13CrossOrderRejectedReturnBitfield13DayCumQty() {
        return ((crossOrderRejectedReturnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #crossOrderRejectedReturnBitfield13()}
     */
    public boolean crossOrderRejectedReturnBitfield13CrossOrderRejectedReturnBitfield13AvgPx() {
        return ((crossOrderRejectedReturnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #crossOrderRejectedReturnBitfield13()}
     */
    public boolean crossOrderRejectedReturnBitfield13CrossOrderRejectedReturnBitfield13DayAvgPx() {
        return ((crossOrderRejectedReturnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #crossOrderRejectedReturnBitfield13()}
     */
    public boolean crossOrderRejectedReturnBitfield13CrossOrderRejectedReturnBitfield13PendingStatus() {
        return ((crossOrderRejectedReturnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #crossOrderRejectedReturnBitfield13()}
     */
    public boolean crossOrderRejectedReturnBitfield13CrossOrderRejectedReturnBitfield13DrillThruProtection() {
        return ((crossOrderRejectedReturnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #crossOrderRejectedReturnBitfield13()}
     */
    public boolean crossOrderRejectedReturnBitfield13CrossOrderRejectedReturnBitfield13MultilegReportingType() {
        return ((crossOrderRejectedReturnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCrossOrderRejectedReturnBitfield13() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossOrderRejectedReturnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOrderRejectedReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet CrossOrderRejected byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCrossOrderRejectedReturnBitfield14()} says it is not on the wire
     */
    public byte crossOrderRejectedReturnBitfield14() {
        if (!hasCrossOrderRejectedReturnBitfield14()) {
            throw new IllegalStateException("Cross Order Rejected Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCrossOrderRejectedReturnBitfield14());
    }

    /**
     * Cross Order Rejected Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #crossOrderRejectedReturnBitfield14()}
     */
    public boolean crossOrderRejectedReturnBitfield14CrossOrderRejectedReturnBitfield14LegCfiCode() {
        return (crossOrderRejectedReturnBitfield14() & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #crossOrderRejectedReturnBitfield14()}
     */
    public boolean crossOrderRejectedReturnBitfield14CrossOrderRejectedReturnBitfield14LegMaturityDate() {
        return ((crossOrderRejectedReturnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #crossOrderRejectedReturnBitfield14()}
     */
    public boolean crossOrderRejectedReturnBitfield14CrossOrderRejectedReturnBitfield14LegStrikePrice() {
        return ((crossOrderRejectedReturnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 14 Room Id
     *
     * @return bit 3 of {@link #crossOrderRejectedReturnBitfield14()}
     */
    public boolean crossOrderRejectedReturnBitfield14CrossOrderRejectedReturnBitfield14RoomId() {
        return ((crossOrderRejectedReturnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #crossOrderRejectedReturnBitfield14()}
     */
    public boolean crossOrderRejectedReturnBitfield14CrossOrderRejectedReturnBitfield14SecondaryExecId() {
        return ((crossOrderRejectedReturnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #crossOrderRejectedReturnBitfield14()}
     */
    public boolean crossOrderRejectedReturnBitfield14CrossOrderRejectedReturnBitfield14UserRequestId() {
        return ((crossOrderRejectedReturnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 14 Sis Username
     *
     * @return bit 6 of {@link #crossOrderRejectedReturnBitfield14()}
     */
    public boolean crossOrderRejectedReturnBitfield14CrossOrderRejectedReturnBitfield14SisUsername() {
        return ((crossOrderRejectedReturnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 14 User Status
     *
     * @return bit 7 of {@link #crossOrderRejectedReturnBitfield14()}
     */
    public boolean crossOrderRejectedReturnBitfield14CrossOrderRejectedReturnBitfield14UserStatus() {
        return ((crossOrderRejectedReturnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCrossOrderRejectedReturnBitfield14() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossOrderRejectedReturnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOrderRejectedReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet CrossOrderRejected byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCrossOrderRejectedReturnBitfield15()} says it is not on the wire
     */
    public byte crossOrderRejectedReturnBitfield15() {
        if (!hasCrossOrderRejectedReturnBitfield15()) {
            throw new IllegalStateException("Cross Order Rejected Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCrossOrderRejectedReturnBitfield15());
    }

    /**
     * Cross Order Rejected Return Bitfield 15 Trade Reporting Indicato
     *
     * @return bit 0 of {@link #crossOrderRejectedReturnBitfield15()}
     */
    public boolean crossOrderRejectedReturnBitfield15CrossOrderRejectedReturnBitfield15TradeReportingIndicato() {
        return (crossOrderRejectedReturnBitfield15() & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #crossOrderRejectedReturnBitfield15()}
     */
    public boolean crossOrderRejectedReturnBitfield15CrossOrderRejectedReturnBitfield15EquityPartyId() {
        return ((crossOrderRejectedReturnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #crossOrderRejectedReturnBitfield15()}
     */
    public boolean crossOrderRejectedReturnBitfield15CrossOrderRejectedReturnBitfield15EquityNbboProtect() {
        return ((crossOrderRejectedReturnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #crossOrderRejectedReturnBitfield15()}
     */
    public boolean crossOrderRejectedReturnBitfield15CrossOrderRejectedReturnBitfield15MassCancelId() {
        return ((crossOrderRejectedReturnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #crossOrderRejectedReturnBitfield15()}
     */
    public boolean crossOrderRejectedReturnBitfield15CrossOrderRejectedReturnBitfield15TradePublishInd() {
        return ((crossOrderRejectedReturnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #crossOrderRejectedReturnBitfield15()}
     */
    public boolean crossOrderRejectedReturnBitfield15CrossOrderRejectedReturnBitfield15ReportTime() {
        return ((crossOrderRejectedReturnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #crossOrderRejectedReturnBitfield15()}
     */
    public boolean crossOrderRejectedReturnBitfield15CrossOrderRejectedReturnBitfield15LegSymbolSfx() {
        return ((crossOrderRejectedReturnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #crossOrderRejectedReturnBitfield15()}
     */
    public boolean crossOrderRejectedReturnBitfield15CrossOrderRejectedReturnBitfield15ClientIdAttr() {
        return ((crossOrderRejectedReturnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCrossOrderRejectedReturnBitfield15() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossOrderRejectedReturnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOrderRejectedReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet CrossOrderRejected byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCrossOrderRejectedReturnBitfield16()} says it is not on the wire
     */
    public byte crossOrderRejectedReturnBitfield16() {
        if (!hasCrossOrderRejectedReturnBitfield16()) {
            throw new IllegalStateException("Cross Order Rejected Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCrossOrderRejectedReturnBitfield16());
    }

    /**
     * Cross Order Rejected Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #crossOrderRejectedReturnBitfield16()}
     */
    public boolean crossOrderRejectedReturnBitfield16CrossOrderRejectedReturnBitfield16FrequentTraderId() {
        return (crossOrderRejectedReturnBitfield16() & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #crossOrderRejectedReturnBitfield16()}
     */
    public boolean crossOrderRejectedReturnBitfield16CrossOrderRejectedReturnBitfield16SessionEligibility() {
        return ((crossOrderRejectedReturnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #crossOrderRejectedReturnBitfield16()}
     */
    public boolean crossOrderRejectedReturnBitfield16CrossOrderRejectedReturnBitfield16ComboOrder() {
        return ((crossOrderRejectedReturnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 16 Compression
     *
     * @return bit 3 of {@link #crossOrderRejectedReturnBitfield16()}
     */
    public boolean crossOrderRejectedReturnBitfield16CrossOrderRejectedReturnBitfield16Compression() {
        return ((crossOrderRejectedReturnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #crossOrderRejectedReturnBitfield16()}
     */
    public boolean crossOrderRejectedReturnBitfield16CrossOrderRejectedReturnBitfield16FloorDestination() {
        return ((crossOrderRejectedReturnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #crossOrderRejectedReturnBitfield16()}
     */
    public boolean crossOrderRejectedReturnBitfield16CrossOrderRejectedReturnBitfield16FloorRoutingInst() {
        return ((crossOrderRejectedReturnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 16 Multi Class Sprd
     *
     * @return bit 6 of {@link #crossOrderRejectedReturnBitfield16()}
     */
    public boolean crossOrderRejectedReturnBitfield16CrossOrderRejectedReturnBitfield16MultiClassSprd() {
        return ((crossOrderRejectedReturnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #crossOrderRejectedReturnBitfield16()}
     */
    public boolean crossOrderRejectedReturnBitfield16CrossOrderRejectedReturnBitfield16OrderOrigin() {
        return ((crossOrderRejectedReturnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCrossOrderRejectedReturnBitfield16() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossOrderRejectedReturnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOrderRejectedReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet CrossOrderRejected byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCrossOrderRejectedReturnBitfield17()} says it is not on the wire
     */
    public byte crossOrderRejectedReturnBitfield17() {
        if (!hasCrossOrderRejectedReturnBitfield17()) {
            throw new IllegalStateException("Cross Order Rejected Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCrossOrderRejectedReturnBitfield17());
    }

    /**
     * Cross Order Rejected Return Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #crossOrderRejectedReturnBitfield17()}
     */
    public boolean crossOrderRejectedReturnBitfield17CrossOrderRejectedReturnBitfield17PriceType() {
        return (crossOrderRejectedReturnBitfield17() & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #crossOrderRejectedReturnBitfield17()}
     */
    public boolean crossOrderRejectedReturnBitfield17CrossOrderRejectedReturnBitfield17StrategyId() {
        return ((crossOrderRejectedReturnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #crossOrderRejectedReturnBitfield17()}
     */
    public boolean crossOrderRejectedReturnBitfield17CrossOrderRejectedReturnBitfield17TradingSessionId() {
        return ((crossOrderRejectedReturnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #crossOrderRejectedReturnBitfield17()}
     */
    public boolean crossOrderRejectedReturnBitfield17CrossOrderRejectedReturnBitfield17TradeThroughAlertType() {
        return ((crossOrderRejectedReturnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #crossOrderRejectedReturnBitfield17()}
     */
    public boolean crossOrderRejectedReturnBitfield17CrossOrderRejectedReturnBitfield17SenderLocationId() {
        return ((crossOrderRejectedReturnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #crossOrderRejectedReturnBitfield17()}
     */
    public boolean crossOrderRejectedReturnBitfield17CrossOrderRejectedReturnBitfield17FloorTraderAcronym() {
        return ((crossOrderRejectedReturnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #crossOrderRejectedReturnBitfield17()}
     */
    public boolean crossOrderRejectedReturnBitfield17CrossOrderRejectedReturnBitfield17ExecLegCfiCode() {
        return ((crossOrderRejectedReturnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #crossOrderRejectedReturnBitfield17()}
     */
    public boolean crossOrderRejectedReturnBitfield17CrossOrderRejectedReturnBitfield17CustOrderHandlingInst() {
        return ((crossOrderRejectedReturnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCrossOrderRejectedReturnBitfield17() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossOrderRejectedReturnBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOrderRejectedReturnBitfield18() {
        return numberOfReturnBitfields() >= 18L;
    }

    /**
     * BitSet CrossOrderRejected byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCrossOrderRejectedReturnBitfield18()} says it is not on the wire
     */
    public byte crossOrderRejectedReturnBitfield18() {
        if (!hasCrossOrderRejectedReturnBitfield18()) {
            throw new IllegalStateException("Cross Order Rejected Return Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCrossOrderRejectedReturnBitfield18());
    }

    /**
     * Cross Order Rejected Return Bitfield 18 Reserved 1
     *
     * @return bit 0 of {@link #crossOrderRejectedReturnBitfield18()}
     */
    public boolean crossOrderRejectedReturnBitfield18CrossOrderRejectedReturnBitfield18Reserved1() {
        return (crossOrderRejectedReturnBitfield18() & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #crossOrderRejectedReturnBitfield18()}
     */
    public boolean crossOrderRejectedReturnBitfield18CrossOrderRejectedReturnBitfield18CrossInitiator() {
        return ((crossOrderRejectedReturnBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #crossOrderRejectedReturnBitfield18()}
     */
    public boolean crossOrderRejectedReturnBitfield18CrossOrderRejectedReturnBitfield18Subreason() {
        return ((crossOrderRejectedReturnBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 18 Cross Trade Flag
     *
     * @return bit 3 of {@link #crossOrderRejectedReturnBitfield18()}
     */
    public boolean crossOrderRejectedReturnBitfield18CrossOrderRejectedReturnBitfield18CrossTradeFlag() {
        return ((crossOrderRejectedReturnBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 18 Reserved 16
     *
     * @return bit 4 of {@link #crossOrderRejectedReturnBitfield18()}
     */
    public boolean crossOrderRejectedReturnBitfield18CrossOrderRejectedReturnBitfield18Reserved16() {
        return ((crossOrderRejectedReturnBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 18 Held
     *
     * @return bit 5 of {@link #crossOrderRejectedReturnBitfield18()}
     */
    public boolean crossOrderRejectedReturnBitfield18CrossOrderRejectedReturnBitfield18Held() {
        return ((crossOrderRejectedReturnBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 18 Locate Broker
     *
     * @return bit 6 of {@link #crossOrderRejectedReturnBitfield18()}
     */
    public boolean crossOrderRejectedReturnBitfield18CrossOrderRejectedReturnBitfield18LocateBroker() {
        return ((crossOrderRejectedReturnBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 18 Reserved 128
     *
     * @return bit 7 of {@link #crossOrderRejectedReturnBitfield18()}
     */
    public boolean crossOrderRejectedReturnBitfield18CrossOrderRejectedReturnBitfield18Reserved128() {
        return ((crossOrderRejectedReturnBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCrossOrderRejectedReturnBitfield18() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossOrderRejectedReturnBitfield19()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOrderRejectedReturnBitfield19() {
        return numberOfReturnBitfields() >= 19L;
    }

    /**
     * BitSet CrossOrderRejected byte 19.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCrossOrderRejectedReturnBitfield19()} says it is not on the wire
     */
    public byte crossOrderRejectedReturnBitfield19() {
        if (!hasCrossOrderRejectedReturnBitfield19()) {
            throw new IllegalStateException("Cross Order Rejected Return Bitfield 19 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCrossOrderRejectedReturnBitfield19());
    }

    /**
     * Cross Order Rejected Return Bitfield 19 Floor Trade Time
     *
     * @return bit 0 of {@link #crossOrderRejectedReturnBitfield19()}
     */
    public boolean crossOrderRejectedReturnBitfield19CrossOrderRejectedReturnBitfield19FloorTradeTime() {
        return (crossOrderRejectedReturnBitfield19() & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 19 Equity Ex Destination
     *
     * @return bit 1 of {@link #crossOrderRejectedReturnBitfield19()}
     */
    public boolean crossOrderRejectedReturnBitfield19CrossOrderRejectedReturnBitfield19EquityExDestination() {
        return ((crossOrderRejectedReturnBitfield19() >>> 1) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 19 Cross On Behalf Of Id
     *
     * @return bit 2 of {@link #crossOrderRejectedReturnBitfield19()}
     */
    public boolean crossOrderRejectedReturnBitfield19CrossOrderRejectedReturnBitfield19CrossOnBehalfOfId() {
        return ((crossOrderRejectedReturnBitfield19() >>> 2) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 19 Cmc Sessions
     *
     * @return bit 3 of {@link #crossOrderRejectedReturnBitfield19()}
     */
    public boolean crossOrderRejectedReturnBitfield19CrossOrderRejectedReturnBitfield19CmcSessions() {
        return ((crossOrderRejectedReturnBitfield19() >>> 3) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 19 Intra Firm Trade Ind
     *
     * @return bit 4 of {@link #crossOrderRejectedReturnBitfield19()}
     */
    public boolean crossOrderRejectedReturnBitfield19CrossOrderRejectedReturnBitfield19IntraFirmTradeInd() {
        return ((crossOrderRejectedReturnBitfield19() >>> 4) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 19 Cmc Match Qty
     *
     * @return bit 5 of {@link #crossOrderRejectedReturnBitfield19()}
     */
    public boolean crossOrderRejectedReturnBitfield19CrossOrderRejectedReturnBitfield19CmcMatchQty() {
        return ((crossOrderRejectedReturnBitfield19() >>> 5) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 19 Stop Px Type
     *
     * @return bit 6 of {@link #crossOrderRejectedReturnBitfield19()}
     */
    public boolean crossOrderRejectedReturnBitfield19CrossOrderRejectedReturnBitfield19StopPxType() {
        return ((crossOrderRejectedReturnBitfield19() >>> 6) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 19 Reserved
     *
     * @return bit 7 of {@link #crossOrderRejectedReturnBitfield19()}
     */
    public boolean crossOrderRejectedReturnBitfield19CrossOrderRejectedReturnBitfield19Reserved() {
        return ((crossOrderRejectedReturnBitfield19() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCrossOrderRejectedReturnBitfield19() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield17() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield18() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossOrderRejectedReturnBitfield20()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOrderRejectedReturnBitfield20() {
        return numberOfReturnBitfields() >= 20L;
    }

    /**
     * BitSet CrossOrderRejected byte 20.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCrossOrderRejectedReturnBitfield20()} says it is not on the wire
     */
    public byte crossOrderRejectedReturnBitfield20() {
        if (!hasCrossOrderRejectedReturnBitfield20()) {
            throw new IllegalStateException("Cross Order Rejected Return Bitfield 20 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCrossOrderRejectedReturnBitfield20());
    }

    /**
     * Cross Order Rejected Return Bitfield 20 Reserved 1
     *
     * @return bit 0 of {@link #crossOrderRejectedReturnBitfield20()}
     */
    public boolean crossOrderRejectedReturnBitfield20CrossOrderRejectedReturnBitfield20Reserved1() {
        return (crossOrderRejectedReturnBitfield20() & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 20 Reserved 2
     *
     * @return bit 1 of {@link #crossOrderRejectedReturnBitfield20()}
     */
    public boolean crossOrderRejectedReturnBitfield20CrossOrderRejectedReturnBitfield20Reserved2() {
        return ((crossOrderRejectedReturnBitfield20() >>> 1) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 20 Reserved 4
     *
     * @return bit 2 of {@link #crossOrderRejectedReturnBitfield20()}
     */
    public boolean crossOrderRejectedReturnBitfield20CrossOrderRejectedReturnBitfield20Reserved4() {
        return ((crossOrderRejectedReturnBitfield20() >>> 2) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 20 Reserved 8
     *
     * @return bit 3 of {@link #crossOrderRejectedReturnBitfield20()}
     */
    public boolean crossOrderRejectedReturnBitfield20CrossOrderRejectedReturnBitfield20Reserved8() {
        return ((crossOrderRejectedReturnBitfield20() >>> 3) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 20 Reserved 16
     *
     * @return bit 4 of {@link #crossOrderRejectedReturnBitfield20()}
     */
    public boolean crossOrderRejectedReturnBitfield20CrossOrderRejectedReturnBitfield20Reserved16() {
        return ((crossOrderRejectedReturnBitfield20() >>> 4) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 20 Reserved 32
     *
     * @return bit 5 of {@link #crossOrderRejectedReturnBitfield20()}
     */
    public boolean crossOrderRejectedReturnBitfield20CrossOrderRejectedReturnBitfield20Reserved32() {
        return ((crossOrderRejectedReturnBitfield20() >>> 5) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 20 Reserved 64
     *
     * @return bit 6 of {@link #crossOrderRejectedReturnBitfield20()}
     */
    public boolean crossOrderRejectedReturnBitfield20CrossOrderRejectedReturnBitfield20Reserved64() {
        return ((crossOrderRejectedReturnBitfield20() >>> 6) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 20 Reserved 128
     *
     * @return bit 7 of {@link #crossOrderRejectedReturnBitfield20()}
     */
    public boolean crossOrderRejectedReturnBitfield20CrossOrderRejectedReturnBitfield20Reserved128() {
        return ((crossOrderRejectedReturnBitfield20() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCrossOrderRejectedReturnBitfield20() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield17() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield18() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield19() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossOrderRejectedReturnBitfield21()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOrderRejectedReturnBitfield21() {
        return numberOfReturnBitfields() >= 21L;
    }

    /**
     * BitSet CrossOrderRejected byte 21.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasCrossOrderRejectedReturnBitfield21()} says it is not on the wire
     */
    public byte crossOrderRejectedReturnBitfield21() {
        if (!hasCrossOrderRejectedReturnBitfield21()) {
            throw new IllegalStateException("Cross Order Rejected Return Bitfield 21 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfCrossOrderRejectedReturnBitfield21());
    }

    /**
     * Cross Order Rejected Return Bitfield 21 Reserved 1
     *
     * @return bit 0 of {@link #crossOrderRejectedReturnBitfield21()}
     */
    public boolean crossOrderRejectedReturnBitfield21CrossOrderRejectedReturnBitfield21Reserved1() {
        return (crossOrderRejectedReturnBitfield21() & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 21 Reserved 2
     *
     * @return bit 1 of {@link #crossOrderRejectedReturnBitfield21()}
     */
    public boolean crossOrderRejectedReturnBitfield21CrossOrderRejectedReturnBitfield21Reserved2() {
        return ((crossOrderRejectedReturnBitfield21() >>> 1) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 21 Reserved 4
     *
     * @return bit 2 of {@link #crossOrderRejectedReturnBitfield21()}
     */
    public boolean crossOrderRejectedReturnBitfield21CrossOrderRejectedReturnBitfield21Reserved4() {
        return ((crossOrderRejectedReturnBitfield21() >>> 2) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 21 Reserved 8
     *
     * @return bit 3 of {@link #crossOrderRejectedReturnBitfield21()}
     */
    public boolean crossOrderRejectedReturnBitfield21CrossOrderRejectedReturnBitfield21Reserved8() {
        return ((crossOrderRejectedReturnBitfield21() >>> 3) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 21 Reserved 16
     *
     * @return bit 4 of {@link #crossOrderRejectedReturnBitfield21()}
     */
    public boolean crossOrderRejectedReturnBitfield21CrossOrderRejectedReturnBitfield21Reserved16() {
        return ((crossOrderRejectedReturnBitfield21() >>> 4) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 21 Reserved 32
     *
     * @return bit 5 of {@link #crossOrderRejectedReturnBitfield21()}
     */
    public boolean crossOrderRejectedReturnBitfield21CrossOrderRejectedReturnBitfield21Reserved32() {
        return ((crossOrderRejectedReturnBitfield21() >>> 5) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 21 Reserved 64
     *
     * @return bit 6 of {@link #crossOrderRejectedReturnBitfield21()}
     */
    public boolean crossOrderRejectedReturnBitfield21CrossOrderRejectedReturnBitfield21Reserved64() {
        return ((crossOrderRejectedReturnBitfield21() >>> 6) & 1L) != 0L;
    }

    /**
     * Cross Order Rejected Return Bitfield 21 Reserved 128
     *
     * @return bit 7 of {@link #crossOrderRejectedReturnBitfield21()}
     */
    public boolean crossOrderRejectedReturnBitfield21CrossOrderRejectedReturnBitfield21Reserved128() {
        return ((crossOrderRejectedReturnBitfield21() >>> 7) & 1L) != 0L;
    }

    private int offsetOfCrossOrderRejectedReturnBitfield21() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield17() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield18() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield19() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield20() ? 1 : 0);
    }

    /**
     * Gets whether {@link #priceLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPriceLong() {
        return (numberOfReturnBitfields() >= 1L) && (hasCrossOrderRejectedReturnBitfield1() && crossOrderRejectedReturnBitfield1CrossOrderRejectedReturnBitfield1Price());
    }

    /**
     * Price Long
     *
     * @return the raw integer, the value times ten to the power of PRICE_LONG_DECIMALS
     * @throws IllegalStateException when {@link #hasPriceLong()} says it is not on the wire
     */
    public long priceLong() {
        if (!hasPriceLong()) {
            throw new IllegalStateException("Price Long is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfPriceLong());
    }

    private int offsetOfPriceLong() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield17() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield18() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield19() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield20() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield21() ? 1 : 0);
    }

    /**
     * Gets whether {@link #execInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecInst() {
        return (numberOfReturnBitfields() >= 1L) && (hasCrossOrderRejectedReturnBitfield1() && crossOrderRejectedReturnBitfield1CrossOrderRejectedReturnBitfield1ExecInst());
    }

    /**
     * Exec Inst
     *
     * @return the value, or null when the protocol declares none for {@link #execInstRaw()}
     * @throws IllegalStateException when {@link #hasExecInst()} says it is not on the wire
     */
    public ExecInst execInst() {
        return ExecInst.get(execInstRaw());
    }

    /**
     * Exec Inst
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasExecInst()} says it is not on the wire
     */
    public char execInstRaw() {
        if (!hasExecInst()) {
            throw new IllegalStateException("Exec Inst is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfExecInst()) & 0xFF);
    }

    private int offsetOfExecInst() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield17() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield18() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield19() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield20() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield21() ? 1 : 0) + (hasPriceLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #symbolLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolLong() {
        return (numberOfReturnBitfields() >= 2L) && (hasCrossOrderRejectedReturnBitfield2() && crossOrderRejectedReturnBitfield2CrossOrderRejectedReturnBitfield2Symbol());
    }

    /**
     * Symbol Long
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSymbolLong()} says it is not on the wire
     */
    public TextView symbolLong() {
        if (!hasSymbolLong()) {
            throw new IllegalStateException("Symbol Long is not on the wire");
        }
        return symbolLongView.wrap(buffer, offset + offsetOfSymbolLong());
    }

    /**
     * Symbol Long
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasSymbolLong()} says it is not on the wire
     */
    public long symbolLongRaw() {
        if (!hasSymbolLong()) {
            throw new IllegalStateException("Symbol Long is not on the wire");
        }
        return Codec.getLongBE(buffer, offset + offsetOfSymbolLong());
    }

    private int offsetOfSymbolLong() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield17() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield18() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield19() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield20() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield21() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderQtyLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderQtyLong() {
        return (numberOfReturnBitfields() >= 3L) && (hasCrossOrderRejectedReturnBitfield3() && crossOrderRejectedReturnBitfield3CrossOrderRejectedReturnBitfield3OrderQty());
    }

    /**
     * Corresponds to OrderQty (38) in Cboe FIX. Order quantity. System limit is 999,999 contracts.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasOrderQtyLong()} says it is not on the wire
     */
    public long orderQtyLong() {
        if (!hasOrderQtyLong()) {
            throw new IllegalStateException("Order Qty Long is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfOrderQtyLong()) & 0xFFFFFFFFL;
    }

    private int offsetOfOrderQtyLong() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield17() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield18() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield19() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield20() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield21() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasSymbolLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #preventMatch()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPreventMatch() {
        return (numberOfReturnBitfields() >= 3L) && (hasCrossOrderRejectedReturnBitfield3() && crossOrderRejectedReturnBitfield3CrossOrderRejectedReturnBitfield3PreventMatch());
    }

    /**
     * Prevent Match
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasPreventMatch()} says it is not on the wire
     */
    public TextView preventMatch() {
        if (!hasPreventMatch()) {
            throw new IllegalStateException("Prevent Match is not on the wire");
        }
        return preventMatchView.wrap(buffer, offset + offsetOfPreventMatch());
    }

    /**
     * Prevent Match
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasPreventMatch()} says it is not on the wire
     */
    public long preventMatchRaw() {
        if (!hasPreventMatch()) {
            throw new IllegalStateException("Prevent Match is not on the wire");
        }
        return Codec.getUnsigned3BE(buffer, offset + offsetOfPreventMatch());
    }

    private int offsetOfPreventMatch() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield17() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield18() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield19() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield20() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield21() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasOrderQtyLong() ? 4 : 0);
    }

    /**
     * Gets whether {@link #maturityDate()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaturityDate() {
        return (numberOfReturnBitfields() >= 4L) && (hasCrossOrderRejectedReturnBitfield4() && crossOrderRejectedReturnBitfield4CrossOrderRejectedReturnBitfield4MaturityDate());
    }

    /**
     * Maturity Date
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasMaturityDate()} says it is not on the wire
     */
    public long maturityDate() {
        if (!hasMaturityDate()) {
            throw new IllegalStateException("Maturity Date is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfMaturityDate()) & 0xFFFFFFFFL;
    }

    private int offsetOfMaturityDate() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield17() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield18() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield19() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield20() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield21() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0);
    }

    /**
     * Gets whether {@link #strikePrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStrikePrice() {
        return (numberOfReturnBitfields() >= 4L) && (hasCrossOrderRejectedReturnBitfield4() && crossOrderRejectedReturnBitfield4CrossOrderRejectedReturnBitfield4StrikePrice());
    }

    /**
     * Strike Price
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     * @throws IllegalStateException when {@link #hasStrikePrice()} says it is not on the wire
     */
    public long strikePrice() {
        if (!hasStrikePrice()) {
            throw new IllegalStateException("Strike Price is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfStrikePrice());
    }

    private int offsetOfStrikePrice() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield17() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield18() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield19() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield20() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield21() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0);
    }

    /**
     * Gets whether {@link #putOrCall()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPutOrCall() {
        return (numberOfReturnBitfields() >= 4L) && (hasCrossOrderRejectedReturnBitfield4() && crossOrderRejectedReturnBitfield4CrossOrderRejectedReturnBitfield4PutOrCall());
    }

    /**
     * Put Or Call
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     * @throws IllegalStateException when {@link #hasPutOrCall()} says it is not on the wire
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * Put Or Call
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasPutOrCall()} says it is not on the wire
     */
    public char putOrCallRaw() {
        if (!hasPutOrCall()) {
            throw new IllegalStateException("Put Or Call is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfPutOrCall()) & 0xFF);
    }

    private int offsetOfPutOrCall() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield17() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield18() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield19() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield20() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield21() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #attributedQuote()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAttributedQuote() {
        return (numberOfReturnBitfields() >= 6L) && (hasCrossOrderRejectedReturnBitfield6() && crossOrderRejectedReturnBitfield6CrossOrderRejectedReturnBitfield6AttributedQuote());
    }

    /**
     * Attributed Quote
     *
     * @return the value, or null when the protocol declares none for {@link #attributedQuoteRaw()}
     * @throws IllegalStateException when {@link #hasAttributedQuote()} says it is not on the wire
     */
    public AttributedQuote attributedQuote() {
        return AttributedQuote.get(attributedQuoteRaw());
    }

    /**
     * Attributed Quote
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasAttributedQuote()} says it is not on the wire
     */
    public char attributedQuoteRaw() {
        if (!hasAttributedQuote()) {
            throw new IllegalStateException("Attributed Quote is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfAttributedQuote()) & 0xFF);
    }

    private int offsetOfAttributedQuote() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield17() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield18() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield19() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield20() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield21() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0);
    }

    /**
     * Gets whether {@link #targetPartyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTargetPartyId() {
        return (numberOfReturnBitfields() >= 9L) && (hasCrossOrderRejectedReturnBitfield9() && crossOrderRejectedReturnBitfield9CrossOrderRejectedReturnBitfield9TargetPartyId());
    }

    /**
     * Target Party Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasTargetPartyId()} says it is not on the wire
     */
    public TextView targetPartyId() {
        if (!hasTargetPartyId()) {
            throw new IllegalStateException("Target Party Id is not on the wire");
        }
        return targetPartyIdView.wrap(buffer, offset + offsetOfTargetPartyId());
    }

    /**
     * Target Party Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasTargetPartyId()} says it is not on the wire
     */
    public long targetPartyIdRaw() {
        if (!hasTargetPartyId()) {
            throw new IllegalStateException("Target Party Id is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfTargetPartyId()) & 0xFFFFFFFFL);
    }

    private int offsetOfTargetPartyId() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield17() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield18() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield19() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield20() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield21() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossType() {
        return (numberOfReturnBitfields() >= 9L) && (hasCrossOrderRejectedReturnBitfield9() && crossOrderRejectedReturnBitfield9CrossOrderRejectedReturnBitfield9CrossType());
    }

    /**
     * Corresponds to CrossType (549) in Cboe FIX. Type of auction order being submitted. This indicates the type of auction that will be initiated upon order entry. 1 = Automated Improvement Mechanism (AIM) 2 = Qualified Contingent Cross (QCC) 3 = Solicitation Cross (SAM) 4 = Position Compression Cross (PCC) (C1 Only)
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     * @throws IllegalStateException when {@link #hasCrossType()} says it is not on the wire
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * Corresponds to CrossType (549) in Cboe FIX. Type of auction order being submitted. This indicates the type of auction that will be initiated upon order entry. 1 = Automated Improvement Mechanism (AIM) 2 = Qualified Contingent Cross (QCC) 3 = Solicitation Cross (SAM) 4 = Position Compression Cross (PCC) (C1 Only)
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCrossType()} says it is not on the wire
     */
    public char crossTypeRaw() {
        if (!hasCrossType()) {
            throw new IllegalStateException("Cross Type is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCrossType()) & 0xFF);
    }

    private int offsetOfCrossType() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield17() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield18() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield19() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield20() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield21() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #crossPrioritization()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossPrioritization() {
        return (numberOfReturnBitfields() >= 9L) && (hasCrossOrderRejectedReturnBitfield9() && crossOrderRejectedReturnBitfield9CrossOrderRejectedReturnBitfield9CrossPrioritization());
    }

    /**
     * Corresponds to CrossPrioritization (550) in Cboe FIX. Indicates which side of the cross order will be prioritized for execution. This identifies the Agency side. 1 = Buy 2 = Sell
     *
     * @return the value, or null when the protocol declares none for {@link #crossPrioritizationRaw()}
     * @throws IllegalStateException when {@link #hasCrossPrioritization()} says it is not on the wire
     */
    public CrossPrioritization crossPrioritization() {
        return CrossPrioritization.get(crossPrioritizationRaw());
    }

    /**
     * Corresponds to CrossPrioritization (550) in Cboe FIX. Indicates which side of the cross order will be prioritized for execution. This identifies the Agency side. 1 = Buy 2 = Sell
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCrossPrioritization()} says it is not on the wire
     */
    public char crossPrioritizationRaw() {
        if (!hasCrossPrioritization()) {
            throw new IllegalStateException("Cross Prioritization is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCrossPrioritization()) & 0xFF);
    }

    private int offsetOfCrossPrioritization() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield17() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield18() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield19() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield20() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield21() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasCrossType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #routingFirmId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingFirmId() {
        return (numberOfReturnBitfields() >= 10L) && (hasCrossOrderRejectedReturnBitfield10() && crossOrderRejectedReturnBitfield10CrossOrderRejectedReturnBitfield10RoutingFirmId());
    }

    /**
     * Routing Firm Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasRoutingFirmId()} says it is not on the wire
     */
    public TextView routingFirmId() {
        if (!hasRoutingFirmId()) {
            throw new IllegalStateException("Routing Firm Id is not on the wire");
        }
        return routingFirmIdView.wrap(buffer, offset + offsetOfRoutingFirmId());
    }

    /**
     * Routing Firm Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasRoutingFirmId()} says it is not on the wire
     */
    public long routingFirmIdRaw() {
        if (!hasRoutingFirmId()) {
            throw new IllegalStateException("Routing Firm Id is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfRoutingFirmId()) & 0xFFFFFFFFL);
    }

    private int offsetOfRoutingFirmId() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield17() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield18() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield19() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield20() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield21() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0);
    }

    /**
     * Gets whether {@link #equityPartyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEquityPartyId() {
        return (numberOfReturnBitfields() >= 15L) && (hasCrossOrderRejectedReturnBitfield15() && crossOrderRejectedReturnBitfield15CrossOrderRejectedReturnBitfield15EquityPartyId());
    }

    /**
     * Equity Party Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasEquityPartyId()} says it is not on the wire
     */
    public TextView equityPartyId() {
        if (!hasEquityPartyId()) {
            throw new IllegalStateException("Equity Party Id is not on the wire");
        }
        return equityPartyIdView.wrap(buffer, offset + offsetOfEquityPartyId());
    }

    /**
     * Equity Party Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasEquityPartyId()} says it is not on the wire
     */
    public long equityPartyIdRaw() {
        if (!hasEquityPartyId()) {
            throw new IllegalStateException("Equity Party Id is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfEquityPartyId()) & 0xFFFFFFFFL);
    }

    private int offsetOfEquityPartyId() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield17() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield18() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield19() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield20() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield21() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasRoutingFirmId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #frequentTraderId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFrequentTraderId() {
        return (numberOfReturnBitfields() >= 16L) && (hasCrossOrderRejectedReturnBitfield16() && crossOrderRejectedReturnBitfield16CrossOrderRejectedReturnBitfield16FrequentTraderId());
    }

    /**
     * Frequent Trader Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasFrequentTraderId()} says it is not on the wire
     */
    public TextView frequentTraderId() {
        if (!hasFrequentTraderId()) {
            throw new IllegalStateException("Frequent Trader Id is not on the wire");
        }
        return frequentTraderIdView.wrap(buffer, offset + offsetOfFrequentTraderId());
    }

    /**
     * Frequent Trader Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasFrequentTraderId()} says it is not on the wire
     */
    public long frequentTraderIdRaw() {
        if (!hasFrequentTraderId()) {
            throw new IllegalStateException("Frequent Trader Id is not on the wire");
        }
        return Codec.getUnsigned6BE(buffer, offset + offsetOfFrequentTraderId());
    }

    private int offsetOfFrequentTraderId() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield17() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield18() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield19() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield20() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield21() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasEquityPartyId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #compression()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCompression() {
        return (numberOfReturnBitfields() >= 16L) && (hasCrossOrderRejectedReturnBitfield16() && crossOrderRejectedReturnBitfield16CrossOrderRejectedReturnBitfield16Compression());
    }

    /**
     * Compression
     *
     * @return the value, or null when the protocol declares none for {@link #compressionRaw()}
     * @throws IllegalStateException when {@link #hasCompression()} says it is not on the wire
     */
    public Compression compression() {
        return Compression.get(compressionRaw());
    }

    /**
     * Compression
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCompression()} says it is not on the wire
     */
    public char compressionRaw() {
        if (!hasCompression()) {
            throw new IllegalStateException("Compression is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCompression()) & 0xFF);
    }

    private int offsetOfCompression() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield17() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield18() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield19() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield20() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield21() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0);
    }

    /**
     * Gets whether {@link #crossInitiator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossInitiator() {
        return (numberOfReturnBitfields() >= 18L) && (hasCrossOrderRejectedReturnBitfield18() && crossOrderRejectedReturnBitfield18CrossOrderRejectedReturnBitfield18CrossInitiator());
    }

    /**
     * Cross Initiator
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasCrossInitiator()} says it is not on the wire
     */
    public TextView crossInitiator() {
        if (!hasCrossInitiator()) {
            throw new IllegalStateException("Cross Initiator is not on the wire");
        }
        return crossInitiatorView.wrap(buffer, offset + offsetOfCrossInitiator());
    }

    /**
     * Cross Initiator
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasCrossInitiator()} says it is not on the wire
     */
    public long crossInitiatorRaw() {
        if (!hasCrossInitiator()) {
            throw new IllegalStateException("Cross Initiator is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfCrossInitiator()) & 0xFFFFFFFFL);
    }

    private int offsetOfCrossInitiator() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield17() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield18() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield19() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield20() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield21() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasCompression() ? 1 : 0);
    }

    /**
     * Gets whether {@link #subreason()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSubreason() {
        return (numberOfReturnBitfields() >= 18L) && (hasCrossOrderRejectedReturnBitfield18() && crossOrderRejectedReturnBitfield18CrossOrderRejectedReturnBitfield18Subreason());
    }

    /**
     * Subreason
     *
     * @return the value, or null when the protocol declares none for {@link #subreasonRaw()}
     * @throws IllegalStateException when {@link #hasSubreason()} says it is not on the wire
     */
    public Subreason subreason() {
        return Subreason.get(subreasonRaw());
    }

    /**
     * Subreason
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasSubreason()} says it is not on the wire
     */
    public char subreasonRaw() {
        if (!hasSubreason()) {
            throw new IllegalStateException("Subreason is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfSubreason()) & 0xFF);
    }

    private int offsetOfSubreason() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield17() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield18() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield19() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield20() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield21() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasCompression() ? 1 : 0) + (hasCrossInitiator() ? 4 : 0);
    }

    /**
     * Gets whether {@link #crossOnBehalfOfId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOnBehalfOfId() {
        return (numberOfReturnBitfields() >= 19L) && (hasCrossOrderRejectedReturnBitfield19() && crossOrderRejectedReturnBitfield19CrossOrderRejectedReturnBitfield19CrossOnBehalfOfId());
    }

    /**
     * Cross On Behalf Of Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasCrossOnBehalfOfId()} says it is not on the wire
     */
    public TextView crossOnBehalfOfId() {
        if (!hasCrossOnBehalfOfId()) {
            throw new IllegalStateException("Cross On Behalf Of Id is not on the wire");
        }
        return crossOnBehalfOfIdView.wrap(buffer, offset + offsetOfCrossOnBehalfOfId());
    }

    /**
     * Cross On Behalf Of Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasCrossOnBehalfOfId()} says it is not on the wire
     */
    public long crossOnBehalfOfIdRaw() {
        if (!hasCrossOnBehalfOfId()) {
            throw new IllegalStateException("Cross On Behalf Of Id is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfCrossOnBehalfOfId()) & 0xFFFFFFFFL);
    }

    private int offsetOfCrossOnBehalfOfId() {
        return 91 + (hasCrossOrderRejectedReturnBitfield1() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield2() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield3() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield4() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield5() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield6() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield7() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield8() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield9() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield10() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield11() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield12() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield13() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield14() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield15() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield16() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield17() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield18() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield19() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield20() ? 1 : 0) + (hasCrossOrderRejectedReturnBitfield21() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasCrossType() ? 1 : 0) + (hasCrossPrioritization() ? 1 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasCompression() ? 1 : 0) + (hasCrossInitiator() ? 4 : 0) + (hasSubreason() ? 1 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", crossId=").append(crossId());
        OrderRejectReason orderRejectReason = orderRejectReason();
        if (orderRejectReason == null) {
            builder.append(", orderRejectReason=").append(orderRejectReasonRaw());
        }
        else {
            builder.append(", orderRejectReason=").append(orderRejectReason.name());
        }
        builder.append(", text=").append(text());
        builder.append(", numberOfReturnBitfields=").append(numberOfReturnBitfields());
        if (hasCrossOrderRejectedReturnBitfield1()) {
            builder.append(", crossOrderRejectedReturnBitfield1=").append(crossOrderRejectedReturnBitfield1());
        }
        if (hasCrossOrderRejectedReturnBitfield2()) {
            builder.append(", crossOrderRejectedReturnBitfield2=").append(crossOrderRejectedReturnBitfield2());
        }
        if (hasCrossOrderRejectedReturnBitfield3()) {
            builder.append(", crossOrderRejectedReturnBitfield3=").append(crossOrderRejectedReturnBitfield3());
        }
        if (hasCrossOrderRejectedReturnBitfield4()) {
            builder.append(", crossOrderRejectedReturnBitfield4=").append(crossOrderRejectedReturnBitfield4());
        }
        if (hasCrossOrderRejectedReturnBitfield5()) {
            builder.append(", crossOrderRejectedReturnBitfield5=").append(crossOrderRejectedReturnBitfield5());
        }
        if (hasCrossOrderRejectedReturnBitfield6()) {
            builder.append(", crossOrderRejectedReturnBitfield6=").append(crossOrderRejectedReturnBitfield6());
        }
        if (hasCrossOrderRejectedReturnBitfield7()) {
            builder.append(", crossOrderRejectedReturnBitfield7=").append(crossOrderRejectedReturnBitfield7());
        }
        if (hasCrossOrderRejectedReturnBitfield8()) {
            builder.append(", crossOrderRejectedReturnBitfield8=").append(crossOrderRejectedReturnBitfield8());
        }
        if (hasCrossOrderRejectedReturnBitfield9()) {
            builder.append(", crossOrderRejectedReturnBitfield9=").append(crossOrderRejectedReturnBitfield9());
        }
        if (hasCrossOrderRejectedReturnBitfield10()) {
            builder.append(", crossOrderRejectedReturnBitfield10=").append(crossOrderRejectedReturnBitfield10());
        }
        if (hasCrossOrderRejectedReturnBitfield11()) {
            builder.append(", crossOrderRejectedReturnBitfield11=").append(crossOrderRejectedReturnBitfield11());
        }
        if (hasCrossOrderRejectedReturnBitfield12()) {
            builder.append(", crossOrderRejectedReturnBitfield12=").append(crossOrderRejectedReturnBitfield12());
        }
        if (hasCrossOrderRejectedReturnBitfield13()) {
            builder.append(", crossOrderRejectedReturnBitfield13=").append(crossOrderRejectedReturnBitfield13());
        }
        if (hasCrossOrderRejectedReturnBitfield14()) {
            builder.append(", crossOrderRejectedReturnBitfield14=").append(crossOrderRejectedReturnBitfield14());
        }
        if (hasCrossOrderRejectedReturnBitfield15()) {
            builder.append(", crossOrderRejectedReturnBitfield15=").append(crossOrderRejectedReturnBitfield15());
        }
        if (hasCrossOrderRejectedReturnBitfield16()) {
            builder.append(", crossOrderRejectedReturnBitfield16=").append(crossOrderRejectedReturnBitfield16());
        }
        if (hasCrossOrderRejectedReturnBitfield17()) {
            builder.append(", crossOrderRejectedReturnBitfield17=").append(crossOrderRejectedReturnBitfield17());
        }
        if (hasCrossOrderRejectedReturnBitfield18()) {
            builder.append(", crossOrderRejectedReturnBitfield18=").append(crossOrderRejectedReturnBitfield18());
        }
        if (hasCrossOrderRejectedReturnBitfield19()) {
            builder.append(", crossOrderRejectedReturnBitfield19=").append(crossOrderRejectedReturnBitfield19());
        }
        if (hasCrossOrderRejectedReturnBitfield20()) {
            builder.append(", crossOrderRejectedReturnBitfield20=").append(crossOrderRejectedReturnBitfield20());
        }
        if (hasCrossOrderRejectedReturnBitfield21()) {
            builder.append(", crossOrderRejectedReturnBitfield21=").append(crossOrderRejectedReturnBitfield21());
        }
        if (hasPriceLong()) {
            builder.append(", priceLong=").append(priceLong());
        }
        if (hasExecInst()) {
            ExecInst execInst = execInst();
            if (execInst == null) {
                builder.append(", execInst=").append(execInstRaw());
            }
            else {
                builder.append(", execInst=").append(execInst.name());
            }
        }
        if (hasSymbolLong()) {
            builder.append(", symbolLong=").append(symbolLong());
        }
        if (hasOrderQtyLong()) {
            builder.append(", orderQtyLong=").append(orderQtyLong());
        }
        if (hasPreventMatch()) {
            builder.append(", preventMatch=").append(preventMatch());
        }
        if (hasMaturityDate()) {
            builder.append(", maturityDate=").append(maturityDate());
        }
        if (hasStrikePrice()) {
            builder.append(", strikePrice=").append(strikePrice());
        }
        if (hasPutOrCall()) {
            PutOrCall putOrCall = putOrCall();
            if (putOrCall == null) {
                builder.append(", putOrCall=").append(putOrCallRaw());
            }
            else {
                builder.append(", putOrCall=").append(putOrCall.name());
            }
        }
        if (hasAttributedQuote()) {
            AttributedQuote attributedQuote = attributedQuote();
            if (attributedQuote == null) {
                builder.append(", attributedQuote=").append(attributedQuoteRaw());
            }
            else {
                builder.append(", attributedQuote=").append(attributedQuote.name());
            }
        }
        if (hasTargetPartyId()) {
            builder.append(", targetPartyId=").append(targetPartyId());
        }
        if (hasCrossType()) {
            CrossType crossType = crossType();
            if (crossType == null) {
                builder.append(", crossType=").append(crossTypeRaw());
            }
            else {
                builder.append(", crossType=").append(crossType.name());
            }
        }
        if (hasCrossPrioritization()) {
            CrossPrioritization crossPrioritization = crossPrioritization();
            if (crossPrioritization == null) {
                builder.append(", crossPrioritization=").append(crossPrioritizationRaw());
            }
            else {
                builder.append(", crossPrioritization=").append(crossPrioritization.name());
            }
        }
        if (hasRoutingFirmId()) {
            builder.append(", routingFirmId=").append(routingFirmId());
        }
        if (hasEquityPartyId()) {
            builder.append(", equityPartyId=").append(equityPartyId());
        }
        if (hasFrequentTraderId()) {
            builder.append(", frequentTraderId=").append(frequentTraderId());
        }
        if (hasCompression()) {
            Compression compression = compression();
            if (compression == null) {
                builder.append(", compression=").append(compressionRaw());
            }
            else {
                builder.append(", compression=").append(compression.name());
            }
        }
        if (hasCrossInitiator()) {
            builder.append(", crossInitiator=").append(crossInitiator());
        }
        if (hasSubreason()) {
            Subreason subreason = subreason();
            if (subreason == null) {
                builder.append(", subreason=").append(subreasonRaw());
            }
            else {
                builder.append(", subreason=").append(subreason.name());
            }
        }
        if (hasCrossOnBehalfOfId()) {
            builder.append(", crossOnBehalfOfId=").append(crossOnBehalfOfId());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
