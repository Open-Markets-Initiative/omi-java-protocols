package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.enums.BaseLiquidityIndicator;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.enums.Capacity;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.enums.CrossExclusionIndicator;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.enums.OpenClose;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.enums.PutOrCall;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.enums.Side;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.enums.SubLiquidityIndicator;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.types.TextView;

/**
 * Represents the TradeCancelOrCorrectMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Used to relay a trade which has been cancelled (busted) or corrected (price or size change only).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCancelOrCorrectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Cancel Or Correct Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 84;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 28;

    /**
     * Where {@link #execRefId()} starts, from the message's start.
     */
    public static final int EXEC_REF_ID_OFFSET = 36;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 44;

    /**
     * Where {@link #baseLiquidityIndicator()} starts, from the message's start.
     */
    public static final int BASE_LIQUIDITY_INDICATOR_OFFSET = 45;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 46;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 50;

    /**
     * Where {@link #lastShares()} starts, from the message's start.
     */
    public static final int LAST_SHARES_OFFSET = 54;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 58;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 4;

    /**
     * Where {@link #correctedPrice()} starts, from the message's start.
     */
    public static final int CORRECTED_PRICE_OFFSET = 66;

    /**
     * The decimal places of {@link #correctedPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CORRECTED_PRICE_DECIMALS = 4;

    /**
     * Where {@link #origTime()} starts, from the message's start.
     */
    public static final int ORIG_TIME_OFFSET = 74;

    /**
     * Where {@link #numberOfReturnBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RETURN_BITFIELDS_OFFSET = 83;

    /**
     * Where {@link #returnBitfield1()} starts, from the message's start.
     */
    public static final int RETURN_BITFIELD_1_OFFSET = 84;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView symbolLongView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView marketingFeeCodeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView targetPartyIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView crossIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView giveUpFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView routingFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCancelOrCorrectMessage() {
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
        if (hasReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield17()) {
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
        if (hasCapacity()) {
            length += 1;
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
        if (hasOpenClose()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCorrectedSize()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSubLiquidityIndicator()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMarketingFeeCode()) {
            length += 2;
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
        if (hasAuctionId()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCmtaNumber()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossId()) {
            length += 20;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasGiveUpFirmId()) {
            length += 4;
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
        if (hasCrossExclusionIndicator()) {
            length += 1;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * The time the event occurred in the Cboe Matching Engine (not the time the message was sent).
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * ID chosen by the client. Characters in the ASCII range 33-126 are allowed, except for comma, semicolon, and pipe.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Order identifier supplied by Cboe. This Identifier corresponds to the identifiers used in Cboe market data products
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Refers to the ExecID of the fill being cancelled or corrected. Corresponds to ExecRefID (19) in Cboe FIX.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execRefId() {
        return Codec.getLongLE(buffer, offset + EXEC_REF_ID_OFFSET);
    }

    /**
     * Corresponds to Side (54) in Cboe FIX.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Base Liquidity Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #baseLiquidityIndicatorRaw()}
     */
    public BaseLiquidityIndicator baseLiquidityIndicator() {
        return BaseLiquidityIndicator.get(baseLiquidityIndicatorRaw());
    }

    /**
     * Base Liquidity Indicator
     *
     * @return the value as it was sent
     */
    public char baseLiquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + BASE_LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Clearing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * Clearing Firm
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
     * Clearing Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * Clearing Account
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingAccountRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_ACCOUNT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Last Shares
     *
     * @return the value
     */
    public long lastShares() {
        return Codec.getIntLE(buffer, offset + LAST_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Last Px
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * For trade corrections, this is the new trade price. For trade breaks, this is set to 0.
     *
     * @return the raw integer, the value times ten to the power of CORRECTED_PRICE_DECIMALS
     */
    public long correctedPrice() {
        return Codec.getLongLE(buffer, offset + CORRECTED_PRICE_OFFSET);
    }

    /**
     * The date and time of the original trade, in GMT. Corresponds to OrigTime (42).
     *
     * @return nanoseconds since the Unix epoch
     */
    public long origTime() {
        return Codec.getLongLE(buffer, offset + ORIG_TIME_OFFSET);
    }

    /**
     * Number of bitfields that follow; the fields they gate are appended to the message.
     *
     * @return the value
     */
    public short numberOfReturnBitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_RETURN_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #returnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet OrderAcknowledgment byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield1()} says it is not on the wire
     */
    public byte returnBitfield1() {
        if (!hasReturnBitfield1()) {
            throw new IllegalStateException("Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1Side() {
        return (returnBitfield1() & 1L) != 0L;
    }

    /**
     * Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1PegDifference() {
        return ((returnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1Price() {
        return ((returnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1ExecInst() {
        return ((returnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1OrdType() {
        return ((returnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1TimeInForce() {
        return ((returnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1MinQty() {
        return ((returnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 1 Max Remove Pct
     *
     * @return bit 7 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1MaxRemovePct() {
        return ((returnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #returnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet OrderAcknowledgment byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield2()} says it is not on the wire
     */
    public byte returnBitfield2() {
        if (!hasReturnBitfield2()) {
            throw new IllegalStateException("Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield2());
    }

    /**
     * Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2Symbol() {
        return (returnBitfield2() & 1L) != 0L;
    }

    /**
     * Return Bitfield 2 Reserved 2
     *
     * @return bit 1 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2Reserved2() {
        return ((returnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 2 Reserved 4
     *
     * @return bit 2 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2Reserved4() {
        return ((returnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 2 Reserved 8
     *
     * @return bit 3 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2Reserved8() {
        return ((returnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 2 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2Reserved16() {
        return ((returnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 2 Reserved 32
     *
     * @return bit 5 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2Reserved32() {
        return ((returnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2Capacity() {
        return ((returnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 2 Contra Trader
     *
     * @return bit 7 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2ContraTrader() {
        return ((returnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield2() {
        return 84 + (hasReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet OrderAcknowledgment byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield3()} says it is not on the wire
     */
    public byte returnBitfield3() {
        if (!hasReturnBitfield3()) {
            throw new IllegalStateException("Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield3());
    }

    /**
     * Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3Account() {
        return (returnBitfield3() & 1L) != 0L;
    }

    /**
     * Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3ClearingFirm() {
        return ((returnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3ClearingAccount() {
        return ((returnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3DisplayIndicator() {
        return ((returnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3MaxFloor() {
        return ((returnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 3 Reserved
     *
     * @return bit 5 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3Reserved() {
        return ((returnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3OrderQty() {
        return ((returnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3PreventMatch() {
        return ((returnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield3() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet OrderAcknowledgment byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield4()} says it is not on the wire
     */
    public byte returnBitfield4() {
        if (!hasReturnBitfield4()) {
            throw new IllegalStateException("Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield4());
    }

    /**
     * Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4MaturityDate() {
        return (returnBitfield4() & 1L) != 0L;
    }

    /**
     * Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4StrikePrice() {
        return ((returnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4PutOrCall() {
        return ((returnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4OpenClose() {
        return ((returnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 4 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4Reserved16() {
        return ((returnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4CorrectedSize() {
        return ((returnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 4 Reserved 64
     *
     * @return bit 6 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4Reserved64() {
        return ((returnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 4 Reserved 128
     *
     * @return bit 7 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4Reserved128() {
        return ((returnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield4() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet OrderAcknowledgment byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield5()} says it is not on the wire
     */
    public byte returnBitfield5() {
        if (!hasReturnBitfield5()) {
            throw new IllegalStateException("Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield5());
    }

    /**
     * Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5OrigClOrdId() {
        return (returnBitfield5() & 1L) != 0L;
    }

    /**
     * Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5LeavesQty() {
        return ((returnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5LastShares() {
        return ((returnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 5 Last Px
     *
     * @return bit 3 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5LastPx() {
        return ((returnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5DisplayPrice() {
        return ((returnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5WorkingPrice() {
        return ((returnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5BaseLiquidityIndicator() {
        return ((returnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5ExpireTime() {
        return ((returnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield5() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet OrderAcknowledgment byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield6()} says it is not on the wire
     */
    public byte returnBitfield6() {
        if (!hasReturnBitfield6()) {
            throw new IllegalStateException("Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield6());
    }

    /**
     * Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6SecondaryOrderId() {
        return (returnBitfield6() & 1L) != 0L;
    }

    /**
     * Return Bitfield 6 Reserved 2
     *
     * @return bit 1 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6Reserved2() {
        return ((returnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6ContraCapacity() {
        return ((returnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 6 Attributed Quote
     *
     * @return bit 3 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6AttributedQuote() {
        return ((returnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 6 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6Reserved16() {
        return ((returnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 6 Reserved 32
     *
     * @return bit 5 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6Reserved32() {
        return ((returnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 6 Reserved 64
     *
     * @return bit 6 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6Reserved64() {
        return ((returnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 6 Reserved 128
     *
     * @return bit 7 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6Reserved128() {
        return ((returnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield6() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet OrderAcknowledgment byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield7()} says it is not on the wire
     */
    public byte returnBitfield7() {
        if (!hasReturnBitfield7()) {
            throw new IllegalStateException("Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield7());
    }

    /**
     * Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7SubLiquidityIndicator() {
        return (returnBitfield7() & 1L) != 0L;
    }

    /**
     * Return Bitfield 7 Reserved 2
     *
     * @return bit 1 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7Reserved2() {
        return ((returnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 7 Reserved 4
     *
     * @return bit 2 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7Reserved4() {
        return ((returnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 7 Reserved 8
     *
     * @return bit 3 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7Reserved8() {
        return ((returnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 7 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7Reserved16() {
        return ((returnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 7 Reserved 32
     *
     * @return bit 5 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7Reserved32() {
        return ((returnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 7 Reserved 64
     *
     * @return bit 6 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7Reserved64() {
        return ((returnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 7 Reserved 128
     *
     * @return bit 7 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7Reserved128() {
        return ((returnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield7() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet OrderAcknowledgment byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield8()} says it is not on the wire
     */
    public byte returnBitfield8() {
        if (!hasReturnBitfield8()) {
            throw new IllegalStateException("Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield8());
    }

    /**
     * Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8FeeCode() {
        return (returnBitfield8() & 1L) != 0L;
    }

    /**
     * Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8EchoText() {
        return ((returnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8StopPx() {
        return ((returnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8RoutingInst() {
        return ((returnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8RoutStrategy() {
        return ((returnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8RouteDeliveryMethod() {
        return ((returnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8ExDestination() {
        return ((returnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 8 Reserved
     *
     * @return bit 7 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8Reserved() {
        return ((returnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield8() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet OrderAcknowledgment byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield9()} says it is not on the wire
     */
    public byte returnBitfield9() {
        if (!hasReturnBitfield9()) {
            throw new IllegalStateException("Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield9());
    }

    /**
     * Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9MarketingFeeCode() {
        return (returnBitfield9() & 1L) != 0L;
    }

    /**
     * Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9TargetPartyId() {
        return ((returnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9AuctionId() {
        return ((returnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 9 Reserved 8
     *
     * @return bit 3 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9Reserved8() {
        return ((returnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 9 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9Reserved16() {
        return ((returnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9CmtaNumber() {
        return ((returnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9CrossType() {
        return ((returnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9CrossPrioritization() {
        return ((returnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield9() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet OrderAcknowledgment byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield10()} says it is not on the wire
     */
    public byte returnBitfield10() {
        if (!hasReturnBitfield10()) {
            throw new IllegalStateException("Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield10());
    }

    /**
     * Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10CrossId() {
        return (returnBitfield10() & 1L) != 0L;
    }

    /**
     * Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10AllocQty() {
        return ((returnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10GiveUpFirmId() {
        return ((returnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 10 Routing Firm Id
     *
     * @return bit 3 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10RoutingFirmId() {
        return ((returnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 10 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10Reserved16() {
        return ((returnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10CrossExclusionIndicator() {
        return ((returnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 10 Reserved 64
     *
     * @return bit 6 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10Reserved64() {
        return ((returnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 10 Reserved 128
     *
     * @return bit 7 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10Reserved128() {
        return ((returnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield10() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet OrderAcknowledgment byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield11()} says it is not on the wire
     */
    public byte returnBitfield11() {
        if (!hasReturnBitfield11()) {
            throw new IllegalStateException("Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield11());
    }

    /**
     * Return Bitfield 11 Reserved 1
     *
     * @return bit 0 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11Reserved1() {
        return (returnBitfield11() & 1L) != 0L;
    }

    /**
     * Return Bitfield 11 Reserved 2
     *
     * @return bit 1 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11Reserved2() {
        return ((returnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 11 Reserved 4
     *
     * @return bit 2 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11Reserved4() {
        return ((returnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 11 Reserved 8
     *
     * @return bit 3 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11Reserved8() {
        return ((returnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 11 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11Reserved16() {
        return ((returnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 11 Reserved 32
     *
     * @return bit 5 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11Reserved32() {
        return ((returnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 11 Reserved 64
     *
     * @return bit 6 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11Reserved64() {
        return ((returnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 11 Reserved 128
     *
     * @return bit 7 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11Reserved128() {
        return ((returnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield11() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet OrderAcknowledgment byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield12()} says it is not on the wire
     */
    public byte returnBitfield12() {
        if (!hasReturnBitfield12()) {
            throw new IllegalStateException("Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield12());
    }

    /**
     * Return Bitfield 12 Reserved 1
     *
     * @return bit 0 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12Reserved1() {
        return (returnBitfield12() & 1L) != 0L;
    }

    /**
     * Return Bitfield 12 Reserved 2
     *
     * @return bit 1 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12Reserved2() {
        return ((returnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 12 Reserved 4
     *
     * @return bit 2 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12Reserved4() {
        return ((returnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 12 Reserved 8
     *
     * @return bit 3 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12Reserved8() {
        return ((returnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 12 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12Reserved16() {
        return ((returnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 12 Reserved 32
     *
     * @return bit 5 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12Reserved32() {
        return ((returnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 12 Reserved 64
     *
     * @return bit 6 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12Reserved64() {
        return ((returnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 12 Clearing Optional Data
     *
     * @return bit 7 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12ClearingOptionalData() {
        return ((returnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield12() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet OrderAcknowledgment byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield13()} says it is not on the wire
     */
    public byte returnBitfield13() {
        if (!hasReturnBitfield13()) {
            throw new IllegalStateException("Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield13());
    }

    /**
     * Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13CumQty() {
        return (returnBitfield13() & 1L) != 0L;
    }

    /**
     * Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13DayOrderQty() {
        return ((returnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13DayCumQty() {
        return ((returnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13AvgPx() {
        return ((returnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13DayAvgPx() {
        return ((returnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 13 Reserved
     *
     * @return bit 5 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13Reserved() {
        return ((returnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13DrillThruProtection() {
        return ((returnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13MultilegReportingType() {
        return ((returnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield13() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet OrderAcknowledgment byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield14()} says it is not on the wire
     */
    public byte returnBitfield14() {
        if (!hasReturnBitfield14()) {
            throw new IllegalStateException("Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield14());
    }

    /**
     * Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14LegCfiCode() {
        return (returnBitfield14() & 1L) != 0L;
    }

    /**
     * Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14LegMaturityDate() {
        return ((returnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14LegStrikePrice() {
        return ((returnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 14 Reserved 8
     *
     * @return bit 3 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14Reserved8() {
        return ((returnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14SecondaryExecId() {
        return ((returnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 14 Reserved 32
     *
     * @return bit 5 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14Reserved32() {
        return ((returnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 14 Reserved 64
     *
     * @return bit 6 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14Reserved64() {
        return ((returnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 14 Reserved 128
     *
     * @return bit 7 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14Reserved128() {
        return ((returnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield14() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet OrderAcknowledgment byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield15()} says it is not on the wire
     */
    public byte returnBitfield15() {
        if (!hasReturnBitfield15()) {
            throw new IllegalStateException("Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield15());
    }

    /**
     * Return Bitfield 15 Reserved 1
     *
     * @return bit 0 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15Reserved1() {
        return (returnBitfield15() & 1L) != 0L;
    }

    /**
     * Return Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15EquityPartyId() {
        return ((returnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 15 Reserved 4
     *
     * @return bit 2 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15Reserved4() {
        return ((returnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15MassCancelId() {
        return ((returnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 15 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15Reserved16() {
        return ((returnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 15 Reserved 32
     *
     * @return bit 5 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15Reserved32() {
        return ((returnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 15 Reserved 64
     *
     * @return bit 6 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15Reserved64() {
        return ((returnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15ClientIdAttr() {
        return ((returnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield15() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet OrderAcknowledgment byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield16()} says it is not on the wire
     */
    public byte returnBitfield16() {
        if (!hasReturnBitfield16()) {
            throw new IllegalStateException("Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield16());
    }

    /**
     * Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16FrequentTraderId() {
        return (returnBitfield16() & 1L) != 0L;
    }

    /**
     * Return Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16SessionEligibility() {
        return ((returnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 16 Reserved 4
     *
     * @return bit 2 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16Reserved4() {
        return ((returnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 16 Reserved 8
     *
     * @return bit 3 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16Reserved8() {
        return ((returnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 16 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16Reserved16() {
        return ((returnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16FloorRoutingInst() {
        return ((returnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 16 Multi Class Sprd
     *
     * @return bit 6 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16MultiClassSprd() {
        return ((returnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16OrderOrigin() {
        return ((returnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield16() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet OrderAcknowledgment byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield17()} says it is not on the wire
     */
    public byte returnBitfield17() {
        if (!hasReturnBitfield17()) {
            throw new IllegalStateException("Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield17());
    }

    /**
     * Return Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17PriceType() {
        return (returnBitfield17() & 1L) != 0L;
    }

    /**
     * Return Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17StrategyId() {
        return ((returnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 17 Reserved 4
     *
     * @return bit 2 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17Reserved4() {
        return ((returnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17TradeThroughAlertType() {
        return ((returnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17SenderLocationId() {
        return ((returnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17FloorTraderAcronym() {
        return ((returnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 17 Reserved 64
     *
     * @return bit 6 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17Reserved64() {
        return ((returnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 17 Reserved 128
     *
     * @return bit 7 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17Reserved128() {
        return ((returnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield17() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbolLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolLong() {
        return (numberOfReturnBitfields() >= 2L) && (hasReturnBitfield2() && returnBitfield2ReturnBitfield2Symbol());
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
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfReturnBitfields() >= 2L) && (hasReturnBitfield2() && returnBitfield2ReturnBitfield2Capacity());
    }

    /**
     * Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     * @throws IllegalStateException when {@link #hasCapacity()} says it is not on the wire
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Capacity
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCapacity()} says it is not on the wire
     */
    public char capacityRaw() {
        if (!hasCapacity()) {
            throw new IllegalStateException("Capacity is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCapacity()) & 0xFF);
    }

    private int offsetOfCapacity() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSymbolLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #maturityDate()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaturityDate() {
        return (numberOfReturnBitfields() >= 4L) && (hasReturnBitfield4() && returnBitfield4ReturnBitfield4MaturityDate());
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
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #strikePrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStrikePrice() {
        return (numberOfReturnBitfields() >= 4L) && (hasReturnBitfield4() && returnBitfield4ReturnBitfield4StrikePrice());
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
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0);
    }

    /**
     * Gets whether {@link #putOrCall()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPutOrCall() {
        return (numberOfReturnBitfields() >= 4L) && (hasReturnBitfield4() && returnBitfield4ReturnBitfield4PutOrCall());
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
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #openClose()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOpenClose() {
        return (numberOfReturnBitfields() >= 4L) && (hasReturnBitfield4() && returnBitfield4ReturnBitfield4OpenClose());
    }

    /**
     * Open Close
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     * @throws IllegalStateException when {@link #hasOpenClose()} says it is not on the wire
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Open Close
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasOpenClose()} says it is not on the wire
     */
    public char openCloseRaw() {
        if (!hasOpenClose()) {
            throw new IllegalStateException("Open Close is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfOpenClose()) & 0xFF);
    }

    private int offsetOfOpenClose() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0);
    }

    /**
     * Gets whether {@link #correctedSize()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCorrectedSize() {
        return (numberOfReturnBitfields() >= 4L) && (hasReturnBitfield4() && returnBitfield4ReturnBitfield4CorrectedSize());
    }

    /**
     * Corrected Size
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasCorrectedSize()} says it is not on the wire
     */
    public long correctedSize() {
        if (!hasCorrectedSize()) {
            throw new IllegalStateException("Corrected Size is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfCorrectedSize()) & 0xFFFFFFFFL;
    }

    private int offsetOfCorrectedSize() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0);
    }

    /**
     * Gets whether {@link #subLiquidityIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSubLiquidityIndicator() {
        return (numberOfReturnBitfields() >= 7L) && (hasReturnBitfield7() && returnBitfield7ReturnBitfield7SubLiquidityIndicator());
    }

    /**
     * Sub Liquidity Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #subLiquidityIndicatorRaw()}
     * @throws IllegalStateException when {@link #hasSubLiquidityIndicator()} says it is not on the wire
     */
    public SubLiquidityIndicator subLiquidityIndicator() {
        return SubLiquidityIndicator.get(subLiquidityIndicatorRaw());
    }

    /**
     * Sub Liquidity Indicator
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasSubLiquidityIndicator()} says it is not on the wire
     */
    public char subLiquidityIndicatorRaw() {
        if (!hasSubLiquidityIndicator()) {
            throw new IllegalStateException("Sub Liquidity Indicator is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfSubLiquidityIndicator()) & 0xFF);
    }

    private int offsetOfSubLiquidityIndicator() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0);
    }

    /**
     * Gets whether {@link #marketingFeeCode()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketingFeeCode() {
        return (numberOfReturnBitfields() >= 9L) && (hasReturnBitfield9() && returnBitfield9ReturnBitfield9MarketingFeeCode());
    }

    /**
     * Marketing Fee Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasMarketingFeeCode()} says it is not on the wire
     */
    public TextView marketingFeeCode() {
        if (!hasMarketingFeeCode()) {
            throw new IllegalStateException("Marketing Fee Code is not on the wire");
        }
        return marketingFeeCodeView.wrap(buffer, offset + offsetOfMarketingFeeCode());
    }

    /**
     * Marketing Fee Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasMarketingFeeCode()} says it is not on the wire
     */
    public long marketingFeeCodeRaw() {
        if (!hasMarketingFeeCode()) {
            throw new IllegalStateException("Marketing Fee Code is not on the wire");
        }
        return (Codec.getShortBE(buffer, offset + offsetOfMarketingFeeCode()) & 0xFFFFL);
    }

    private int offsetOfMarketingFeeCode() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSubLiquidityIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #targetPartyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTargetPartyId() {
        return (numberOfReturnBitfields() >= 9L) && (hasReturnBitfield9() && returnBitfield9ReturnBitfield9TargetPartyId());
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
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0);
    }

    /**
     * Gets whether {@link #auctionId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAuctionId() {
        return (numberOfReturnBitfields() >= 9L) && (hasReturnBitfield9() && returnBitfield9ReturnBitfield9AuctionId());
    }

    /**
     * Auction Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     * @throws IllegalStateException when {@link #hasAuctionId()} says it is not on the wire
     */
    public long auctionId() {
        if (!hasAuctionId()) {
            throw new IllegalStateException("Auction Id is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfAuctionId());
    }

    private int offsetOfAuctionId() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #cmtaNumber()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCmtaNumber() {
        return (numberOfReturnBitfields() >= 9L) && (hasReturnBitfield9() && returnBitfield9ReturnBitfield9CmtaNumber());
    }

    /**
     * Cmta Number
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasCmtaNumber()} says it is not on the wire
     */
    public long cmtaNumber() {
        if (!hasCmtaNumber()) {
            throw new IllegalStateException("Cmta Number is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfCmtaNumber()) & 0xFFFFFFFFL;
    }

    private int offsetOfCmtaNumber() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0);
    }

    /**
     * Gets whether {@link #crossId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossId() {
        return (numberOfReturnBitfields() >= 10L) && (hasReturnBitfield10() && returnBitfield10ReturnBitfield10CrossId());
    }

    /**
     * Corresponds to CrossID (548) in Cboe FIX.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasCrossId()} says it is not on the wire
     */
    public TextView crossId() {
        if (!hasCrossId()) {
            throw new IllegalStateException("Cross Id is not on the wire");
        }
        return crossIdView.wrap(buffer, offset + offsetOfCrossId());
    }

    private int offsetOfCrossId() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0);
    }

    /**
     * Gets whether {@link #giveUpFirmId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasGiveUpFirmId() {
        return (numberOfReturnBitfields() >= 10L) && (hasReturnBitfield10() && returnBitfield10ReturnBitfield10GiveUpFirmId());
    }

    /**
     * Give Up Firm Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasGiveUpFirmId()} says it is not on the wire
     */
    public TextView giveUpFirmId() {
        if (!hasGiveUpFirmId()) {
            throw new IllegalStateException("Give Up Firm Id is not on the wire");
        }
        return giveUpFirmIdView.wrap(buffer, offset + offsetOfGiveUpFirmId());
    }

    /**
     * Give Up Firm Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasGiveUpFirmId()} says it is not on the wire
     */
    public long giveUpFirmIdRaw() {
        if (!hasGiveUpFirmId()) {
            throw new IllegalStateException("Give Up Firm Id is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfGiveUpFirmId()) & 0xFFFFFFFFL);
    }

    private int offsetOfGiveUpFirmId() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0);
    }

    /**
     * Gets whether {@link #routingFirmId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingFirmId() {
        return (numberOfReturnBitfields() >= 10L) && (hasReturnBitfield10() && returnBitfield10ReturnBitfield10RoutingFirmId());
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
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasGiveUpFirmId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #crossExclusionIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossExclusionIndicator() {
        return (numberOfReturnBitfields() >= 10L) && (hasReturnBitfield10() && returnBitfield10ReturnBitfield10CrossExclusionIndicator());
    }

    /**
     * Cross Exclusion Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #crossExclusionIndicatorRaw()}
     * @throws IllegalStateException when {@link #hasCrossExclusionIndicator()} says it is not on the wire
     */
    public CrossExclusionIndicator crossExclusionIndicator() {
        return CrossExclusionIndicator.get(crossExclusionIndicatorRaw());
    }

    /**
     * Cross Exclusion Indicator
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCrossExclusionIndicator()} says it is not on the wire
     */
    public char crossExclusionIndicatorRaw() {
        if (!hasCrossExclusionIndicator()) {
            throw new IllegalStateException("Cross Exclusion Indicator is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCrossExclusionIndicator()) & 0xFF);
    }

    private int offsetOfCrossExclusionIndicator() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", execRefId=").append(Long.toUnsignedString(execRefId()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        BaseLiquidityIndicator baseLiquidityIndicator = baseLiquidityIndicator();
        if (baseLiquidityIndicator == null) {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicatorRaw());
        }
        else {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicator.name());
        }
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", clearingAccount=").append(clearingAccount());
        builder.append(", lastShares=").append(lastShares());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", correctedPrice=").append(correctedPrice());
        builder.append(", origTime=").append(origTime());
        builder.append(", numberOfReturnBitfields=").append(numberOfReturnBitfields());
        if (hasReturnBitfield1()) {
            builder.append(", returnBitfield1=").append(returnBitfield1());
        }
        if (hasReturnBitfield2()) {
            builder.append(", returnBitfield2=").append(returnBitfield2());
        }
        if (hasReturnBitfield3()) {
            builder.append(", returnBitfield3=").append(returnBitfield3());
        }
        if (hasReturnBitfield4()) {
            builder.append(", returnBitfield4=").append(returnBitfield4());
        }
        if (hasReturnBitfield5()) {
            builder.append(", returnBitfield5=").append(returnBitfield5());
        }
        if (hasReturnBitfield6()) {
            builder.append(", returnBitfield6=").append(returnBitfield6());
        }
        if (hasReturnBitfield7()) {
            builder.append(", returnBitfield7=").append(returnBitfield7());
        }
        if (hasReturnBitfield8()) {
            builder.append(", returnBitfield8=").append(returnBitfield8());
        }
        if (hasReturnBitfield9()) {
            builder.append(", returnBitfield9=").append(returnBitfield9());
        }
        if (hasReturnBitfield10()) {
            builder.append(", returnBitfield10=").append(returnBitfield10());
        }
        if (hasReturnBitfield11()) {
            builder.append(", returnBitfield11=").append(returnBitfield11());
        }
        if (hasReturnBitfield12()) {
            builder.append(", returnBitfield12=").append(returnBitfield12());
        }
        if (hasReturnBitfield13()) {
            builder.append(", returnBitfield13=").append(returnBitfield13());
        }
        if (hasReturnBitfield14()) {
            builder.append(", returnBitfield14=").append(returnBitfield14());
        }
        if (hasReturnBitfield15()) {
            builder.append(", returnBitfield15=").append(returnBitfield15());
        }
        if (hasReturnBitfield16()) {
            builder.append(", returnBitfield16=").append(returnBitfield16());
        }
        if (hasReturnBitfield17()) {
            builder.append(", returnBitfield17=").append(returnBitfield17());
        }
        if (hasSymbolLong()) {
            builder.append(", symbolLong=").append(symbolLong());
        }
        if (hasCapacity()) {
            Capacity capacity = capacity();
            if (capacity == null) {
                builder.append(", capacity=").append(capacityRaw());
            }
            else {
                builder.append(", capacity=").append(capacity.name());
            }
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
        if (hasOpenClose()) {
            OpenClose openClose = openClose();
            if (openClose == null) {
                builder.append(", openClose=").append(openCloseRaw());
            }
            else {
                builder.append(", openClose=").append(openClose.name());
            }
        }
        if (hasCorrectedSize()) {
            builder.append(", correctedSize=").append(correctedSize());
        }
        if (hasSubLiquidityIndicator()) {
            SubLiquidityIndicator subLiquidityIndicator = subLiquidityIndicator();
            if (subLiquidityIndicator == null) {
                builder.append(", subLiquidityIndicator=").append(subLiquidityIndicatorRaw());
            }
            else {
                builder.append(", subLiquidityIndicator=").append(subLiquidityIndicator.name());
            }
        }
        if (hasMarketingFeeCode()) {
            builder.append(", marketingFeeCode=").append(marketingFeeCode());
        }
        if (hasTargetPartyId()) {
            builder.append(", targetPartyId=").append(targetPartyId());
        }
        if (hasAuctionId()) {
            builder.append(", auctionId=").append(Long.toUnsignedString(auctionId()));
        }
        if (hasCmtaNumber()) {
            builder.append(", cmtaNumber=").append(cmtaNumber());
        }
        if (hasCrossId()) {
            builder.append(", crossId=").append(crossId());
        }
        if (hasGiveUpFirmId()) {
            builder.append(", giveUpFirmId=").append(giveUpFirmId());
        }
        if (hasRoutingFirmId()) {
            builder.append(", routingFirmId=").append(routingFirmId());
        }
        if (hasCrossExclusionIndicator()) {
            CrossExclusionIndicator crossExclusionIndicator = crossExclusionIndicator();
            if (crossExclusionIndicator == null) {
                builder.append(", crossExclusionIndicator=").append(crossExclusionIndicatorRaw());
            }
            else {
                builder.append(", crossExclusionIndicator=").append(crossExclusionIndicator.name());
            }
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
