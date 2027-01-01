package omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_40.messages.application;

import omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_40.enums.Capacity;
import omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_40.enums.IdSource;
import omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_40.enums.Reason;
import omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_40.types.Codec;
import omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_40.types.Flyweight;
import omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_40.types.Message;
import omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_40.types.TextView;

/**
 * Represents the QuoteRejectV2Message message from the TradeReporting protocol.
 *
 * <p>
 * Quote Reject V2 Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteRejectV2Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Reject V 2 Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 83;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 0;

    /**
     * Where {@link #reason()} starts, from the message's start.
     */
    public static final int REASON_OFFSET = 20;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 21;

    /**
     * Where {@link #numberOfReturnBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RETURN_BITFIELDS_OFFSET = 82;

    /**
     * Where {@link #quoteRejectV2ReturnBitfield1()} starts, from the message's start.
     */
    public static final int QUOTE_REJECT_V2_RETURN_BITFIELD_1_OFFSET = 83;

    /**
     * The decimal places of {@link #bidPx()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_DECIMALS = 4;

    /**
     * The decimal places of {@link #offerPx()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PX_DECIMALS = 4;

    private final TextView quoteIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(60, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView securityIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView securityExchangeView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteRejectV2Message() {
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
        if (hasQuoteRejectV2ReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasQuoteRejectV2ReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasQuoteRejectV2ReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasQuoteRejectV2ReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasQuoteRejectV2ReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasQuoteRejectV2ReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasQuoteRejectV2ReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasQuoteRejectV2ReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasQuoteRejectV2ReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasQuoteRejectV2ReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasQuoteRejectV2ReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasQuoteRejectV2ReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasQuoteRejectV2ReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasQuoteRejectV2ReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasQuoteRejectV2ReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasQuoteRejectV2ReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasQuoteRejectV2ReturnBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasQuoteRejectV2ReturnBitfield18()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasQuoteRejectV2ReturnBitfield19()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSymbol()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCurrency()) {
            length += 3;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasIdSource()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSecurityId()) {
            length += 16;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSecurityExchange()) {
            length += 4;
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
        if (hasClearingFirm()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasBidPx()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasBidSize()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOfferPx()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOfferSize()) {
            length += 4;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Corresponds to QuoteID (117) in Cboe FIX. Mandatory unique ID chosen by client for a Quote or QuoteCancel. 18 characters or less. Characters in ASCII range 33–126 are allowed, except for comma, semi- colon, and pipe. Please note that the last two bytes are for inter- nal use. Note: Cboe only enforces the uniqueness of QuoteID values among currently live quotes. However, we strongly recommend that you keep your QuoteID values day unique.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteId() {
        return quoteIdView.wrap(buffer, offset + QUOTE_ID_OFFSET);
    }

    /**
     * Reason for a Trade Capture Report reject or decline. See Reason Codes (§ 8, p. 73) for a list of possible reasons.
     *
     * @return the value, or null when the protocol declares none for {@link #reasonRaw()}
     */
    public Reason reason() {
        return Reason.get(reasonRaw());
    }

    /**
     * Reason for a Trade Capture Report reject or decline. See Reason Codes (§ 8, p. 73) for a list of possible reasons.
     *
     * @return the value as it was sent
     */
    public char reasonRaw() {
        return (char) (buffer.getByte(offset + REASON_OFFSET) & 0xFF);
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
     * Gets whether {@link #quoteRejectV2ReturnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasQuoteRejectV2ReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet QuoteRejectV2 byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasQuoteRejectV2ReturnBitfield1()} says it is not on the wire
     */
    public byte quoteRejectV2ReturnBitfield1() {
        if (!hasQuoteRejectV2ReturnBitfield1()) {
            throw new IllegalStateException("Quote Reject V 2 Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + QUOTE_REJECT_V2_RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * Quote Reject V 2 Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #quoteRejectV2ReturnBitfield1()}
     */
    public boolean quoteRejectV2ReturnBitfield1QuoteRejectV2ReturnBitfield1Side() {
        return (quoteRejectV2ReturnBitfield1() & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #quoteRejectV2ReturnBitfield1()}
     */
    public boolean quoteRejectV2ReturnBitfield1QuoteRejectV2ReturnBitfield1PegDifference() {
        return ((quoteRejectV2ReturnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #quoteRejectV2ReturnBitfield1()}
     */
    public boolean quoteRejectV2ReturnBitfield1QuoteRejectV2ReturnBitfield1Price() {
        return ((quoteRejectV2ReturnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #quoteRejectV2ReturnBitfield1()}
     */
    public boolean quoteRejectV2ReturnBitfield1QuoteRejectV2ReturnBitfield1ExecInst() {
        return ((quoteRejectV2ReturnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #quoteRejectV2ReturnBitfield1()}
     */
    public boolean quoteRejectV2ReturnBitfield1QuoteRejectV2ReturnBitfield1OrdType() {
        return ((quoteRejectV2ReturnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #quoteRejectV2ReturnBitfield1()}
     */
    public boolean quoteRejectV2ReturnBitfield1QuoteRejectV2ReturnBitfield1TimeInForce() {
        return ((quoteRejectV2ReturnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #quoteRejectV2ReturnBitfield1()}
     */
    public boolean quoteRejectV2ReturnBitfield1QuoteRejectV2ReturnBitfield1MinQty() {
        return ((quoteRejectV2ReturnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 1 Max Remove Pct
     *
     * @return bit 7 of {@link #quoteRejectV2ReturnBitfield1()}
     */
    public boolean quoteRejectV2ReturnBitfield1QuoteRejectV2ReturnBitfield1MaxRemovePct() {
        return ((quoteRejectV2ReturnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #quoteRejectV2ReturnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasQuoteRejectV2ReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet QuoteRejectV2 byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasQuoteRejectV2ReturnBitfield2()} says it is not on the wire
     */
    public byte quoteRejectV2ReturnBitfield2() {
        if (!hasQuoteRejectV2ReturnBitfield2()) {
            throw new IllegalStateException("Quote Reject V 2 Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfQuoteRejectV2ReturnBitfield2());
    }

    /**
     * Quote Reject V 2 Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #quoteRejectV2ReturnBitfield2()}
     */
    public boolean quoteRejectV2ReturnBitfield2QuoteRejectV2ReturnBitfield2Symbol() {
        return (quoteRejectV2ReturnBitfield2() & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #quoteRejectV2ReturnBitfield2()}
     */
    public boolean quoteRejectV2ReturnBitfield2QuoteRejectV2ReturnBitfield2SymbolSfx() {
        return ((quoteRejectV2ReturnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 2 Currency
     *
     * @return bit 2 of {@link #quoteRejectV2ReturnBitfield2()}
     */
    public boolean quoteRejectV2ReturnBitfield2QuoteRejectV2ReturnBitfield2Currency() {
        return ((quoteRejectV2ReturnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #quoteRejectV2ReturnBitfield2()}
     */
    public boolean quoteRejectV2ReturnBitfield2QuoteRejectV2ReturnBitfield2IdSource() {
        return ((quoteRejectV2ReturnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #quoteRejectV2ReturnBitfield2()}
     */
    public boolean quoteRejectV2ReturnBitfield2QuoteRejectV2ReturnBitfield2SecurityId() {
        return ((quoteRejectV2ReturnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #quoteRejectV2ReturnBitfield2()}
     */
    public boolean quoteRejectV2ReturnBitfield2QuoteRejectV2ReturnBitfield2SecurityExchange() {
        return ((quoteRejectV2ReturnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #quoteRejectV2ReturnBitfield2()}
     */
    public boolean quoteRejectV2ReturnBitfield2QuoteRejectV2ReturnBitfield2Capacity() {
        return ((quoteRejectV2ReturnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 2 Reserved
     *
     * @return bit 7 of {@link #quoteRejectV2ReturnBitfield2()}
     */
    public boolean quoteRejectV2ReturnBitfield2QuoteRejectV2ReturnBitfield2Reserved() {
        return ((quoteRejectV2ReturnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfQuoteRejectV2ReturnBitfield2() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #quoteRejectV2ReturnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasQuoteRejectV2ReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet QuoteRejectV2 byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasQuoteRejectV2ReturnBitfield3()} says it is not on the wire
     */
    public byte quoteRejectV2ReturnBitfield3() {
        if (!hasQuoteRejectV2ReturnBitfield3()) {
            throw new IllegalStateException("Quote Reject V 2 Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfQuoteRejectV2ReturnBitfield3());
    }

    /**
     * Quote Reject V 2 Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #quoteRejectV2ReturnBitfield3()}
     */
    public boolean quoteRejectV2ReturnBitfield3QuoteRejectV2ReturnBitfield3Account() {
        return (quoteRejectV2ReturnBitfield3() & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #quoteRejectV2ReturnBitfield3()}
     */
    public boolean quoteRejectV2ReturnBitfield3QuoteRejectV2ReturnBitfield3ClearingFirm() {
        return ((quoteRejectV2ReturnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #quoteRejectV2ReturnBitfield3()}
     */
    public boolean quoteRejectV2ReturnBitfield3QuoteRejectV2ReturnBitfield3ClearingAccount() {
        return ((quoteRejectV2ReturnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #quoteRejectV2ReturnBitfield3()}
     */
    public boolean quoteRejectV2ReturnBitfield3QuoteRejectV2ReturnBitfield3DisplayIndicator() {
        return ((quoteRejectV2ReturnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #quoteRejectV2ReturnBitfield3()}
     */
    public boolean quoteRejectV2ReturnBitfield3QuoteRejectV2ReturnBitfield3MaxFloor() {
        return ((quoteRejectV2ReturnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #quoteRejectV2ReturnBitfield3()}
     */
    public boolean quoteRejectV2ReturnBitfield3QuoteRejectV2ReturnBitfield3DiscretionAmount() {
        return ((quoteRejectV2ReturnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #quoteRejectV2ReturnBitfield3()}
     */
    public boolean quoteRejectV2ReturnBitfield3QuoteRejectV2ReturnBitfield3OrderQty() {
        return ((quoteRejectV2ReturnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #quoteRejectV2ReturnBitfield3()}
     */
    public boolean quoteRejectV2ReturnBitfield3QuoteRejectV2ReturnBitfield3PreventMatch() {
        return ((quoteRejectV2ReturnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfQuoteRejectV2ReturnBitfield3() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #quoteRejectV2ReturnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasQuoteRejectV2ReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet QuoteRejectV2 byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasQuoteRejectV2ReturnBitfield4()} says it is not on the wire
     */
    public byte quoteRejectV2ReturnBitfield4() {
        if (!hasQuoteRejectV2ReturnBitfield4()) {
            throw new IllegalStateException("Quote Reject V 2 Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfQuoteRejectV2ReturnBitfield4());
    }

    /**
     * Quote Reject V 2 Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #quoteRejectV2ReturnBitfield4()}
     */
    public boolean quoteRejectV2ReturnBitfield4QuoteRejectV2ReturnBitfield4MaturityDate() {
        return (quoteRejectV2ReturnBitfield4() & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #quoteRejectV2ReturnBitfield4()}
     */
    public boolean quoteRejectV2ReturnBitfield4QuoteRejectV2ReturnBitfield4StrikePrice() {
        return ((quoteRejectV2ReturnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #quoteRejectV2ReturnBitfield4()}
     */
    public boolean quoteRejectV2ReturnBitfield4QuoteRejectV2ReturnBitfield4PutOrCall() {
        return ((quoteRejectV2ReturnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #quoteRejectV2ReturnBitfield4()}
     */
    public boolean quoteRejectV2ReturnBitfield4QuoteRejectV2ReturnBitfield4OpenClose() {
        return ((quoteRejectV2ReturnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #quoteRejectV2ReturnBitfield4()}
     */
    public boolean quoteRejectV2ReturnBitfield4QuoteRejectV2ReturnBitfield4ClOrdIdBatch() {
        return ((quoteRejectV2ReturnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #quoteRejectV2ReturnBitfield4()}
     */
    public boolean quoteRejectV2ReturnBitfield4QuoteRejectV2ReturnBitfield4CorrectedSize() {
        return ((quoteRejectV2ReturnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #quoteRejectV2ReturnBitfield4()}
     */
    public boolean quoteRejectV2ReturnBitfield4QuoteRejectV2ReturnBitfield4PartyId() {
        return ((quoteRejectV2ReturnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #quoteRejectV2ReturnBitfield4()}
     */
    public boolean quoteRejectV2ReturnBitfield4QuoteRejectV2ReturnBitfield4AccessFee() {
        return ((quoteRejectV2ReturnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfQuoteRejectV2ReturnBitfield4() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #quoteRejectV2ReturnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasQuoteRejectV2ReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet QuoteRejectV2 byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasQuoteRejectV2ReturnBitfield5()} says it is not on the wire
     */
    public byte quoteRejectV2ReturnBitfield5() {
        if (!hasQuoteRejectV2ReturnBitfield5()) {
            throw new IllegalStateException("Quote Reject V 2 Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfQuoteRejectV2ReturnBitfield5());
    }

    /**
     * Quote Reject V 2 Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #quoteRejectV2ReturnBitfield5()}
     */
    public boolean quoteRejectV2ReturnBitfield5QuoteRejectV2ReturnBitfield5OrigClOrdId() {
        return (quoteRejectV2ReturnBitfield5() & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #quoteRejectV2ReturnBitfield5()}
     */
    public boolean quoteRejectV2ReturnBitfield5QuoteRejectV2ReturnBitfield5LeavesQty() {
        return ((quoteRejectV2ReturnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #quoteRejectV2ReturnBitfield5()}
     */
    public boolean quoteRejectV2ReturnBitfield5QuoteRejectV2ReturnBitfield5LastShares() {
        return ((quoteRejectV2ReturnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 5 Last Price
     *
     * @return bit 3 of {@link #quoteRejectV2ReturnBitfield5()}
     */
    public boolean quoteRejectV2ReturnBitfield5QuoteRejectV2ReturnBitfield5LastPrice() {
        return ((quoteRejectV2ReturnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #quoteRejectV2ReturnBitfield5()}
     */
    public boolean quoteRejectV2ReturnBitfield5QuoteRejectV2ReturnBitfield5DisplayPrice() {
        return ((quoteRejectV2ReturnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #quoteRejectV2ReturnBitfield5()}
     */
    public boolean quoteRejectV2ReturnBitfield5QuoteRejectV2ReturnBitfield5WorkingPrice() {
        return ((quoteRejectV2ReturnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #quoteRejectV2ReturnBitfield5()}
     */
    public boolean quoteRejectV2ReturnBitfield5QuoteRejectV2ReturnBitfield5BaseLiquidityIndicator() {
        return ((quoteRejectV2ReturnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #quoteRejectV2ReturnBitfield5()}
     */
    public boolean quoteRejectV2ReturnBitfield5QuoteRejectV2ReturnBitfield5ExpireTime() {
        return ((quoteRejectV2ReturnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfQuoteRejectV2ReturnBitfield5() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #quoteRejectV2ReturnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasQuoteRejectV2ReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet QuoteRejectV2 byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasQuoteRejectV2ReturnBitfield6()} says it is not on the wire
     */
    public byte quoteRejectV2ReturnBitfield6() {
        if (!hasQuoteRejectV2ReturnBitfield6()) {
            throw new IllegalStateException("Quote Reject V 2 Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfQuoteRejectV2ReturnBitfield6());
    }

    /**
     * Quote Reject V 2 Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #quoteRejectV2ReturnBitfield6()}
     */
    public boolean quoteRejectV2ReturnBitfield6QuoteRejectV2ReturnBitfield6SecondaryOrderId() {
        return (quoteRejectV2ReturnBitfield6() & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #quoteRejectV2ReturnBitfield6()}
     */
    public boolean quoteRejectV2ReturnBitfield6QuoteRejectV2ReturnBitfield6Ccp() {
        return ((quoteRejectV2ReturnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #quoteRejectV2ReturnBitfield6()}
     */
    public boolean quoteRejectV2ReturnBitfield6QuoteRejectV2ReturnBitfield6ContraCapacity() {
        return ((quoteRejectV2ReturnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 6 Attributed Quote
     *
     * @return bit 3 of {@link #quoteRejectV2ReturnBitfield6()}
     */
    public boolean quoteRejectV2ReturnBitfield6QuoteRejectV2ReturnBitfield6AttributedQuote() {
        return ((quoteRejectV2ReturnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #quoteRejectV2ReturnBitfield6()}
     */
    public boolean quoteRejectV2ReturnBitfield6QuoteRejectV2ReturnBitfield6ExtExecInst() {
        return ((quoteRejectV2ReturnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #quoteRejectV2ReturnBitfield6()}
     */
    public boolean quoteRejectV2ReturnBitfield6QuoteRejectV2ReturnBitfield6BulkOrderIds() {
        return ((quoteRejectV2ReturnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #quoteRejectV2ReturnBitfield6()}
     */
    public boolean quoteRejectV2ReturnBitfield6QuoteRejectV2ReturnBitfield6BulkRejectReasons() {
        return ((quoteRejectV2ReturnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #quoteRejectV2ReturnBitfield6()}
     */
    public boolean quoteRejectV2ReturnBitfield6QuoteRejectV2ReturnBitfield6PartyRole() {
        return ((quoteRejectV2ReturnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfQuoteRejectV2ReturnBitfield6() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #quoteRejectV2ReturnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasQuoteRejectV2ReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet QuoteRejectV2 byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasQuoteRejectV2ReturnBitfield7()} says it is not on the wire
     */
    public byte quoteRejectV2ReturnBitfield7() {
        if (!hasQuoteRejectV2ReturnBitfield7()) {
            throw new IllegalStateException("Quote Reject V 2 Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfQuoteRejectV2ReturnBitfield7());
    }

    /**
     * Quote Reject V 2 Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #quoteRejectV2ReturnBitfield7()}
     */
    public boolean quoteRejectV2ReturnBitfield7QuoteRejectV2ReturnBitfield7SubLiquidityIndicator() {
        return (quoteRejectV2ReturnBitfield7() & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #quoteRejectV2ReturnBitfield7()}
     */
    public boolean quoteRejectV2ReturnBitfield7QuoteRejectV2ReturnBitfield7TradeReportTypeReturn() {
        return ((quoteRejectV2ReturnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #quoteRejectV2ReturnBitfield7()}
     */
    public boolean quoteRejectV2ReturnBitfield7QuoteRejectV2ReturnBitfield7TradePublishIndReturn() {
        return ((quoteRejectV2ReturnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 7 Text
     *
     * @return bit 3 of {@link #quoteRejectV2ReturnBitfield7()}
     */
    public boolean quoteRejectV2ReturnBitfield7QuoteRejectV2ReturnBitfield7Text() {
        return ((quoteRejectV2ReturnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 7 Bid
     *
     * @return bit 4 of {@link #quoteRejectV2ReturnBitfield7()}
     */
    public boolean quoteRejectV2ReturnBitfield7QuoteRejectV2ReturnBitfield7Bid() {
        return ((quoteRejectV2ReturnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 7 Offer
     *
     * @return bit 5 of {@link #quoteRejectV2ReturnBitfield7()}
     */
    public boolean quoteRejectV2ReturnBitfield7QuoteRejectV2ReturnBitfield7Offer() {
        return ((quoteRejectV2ReturnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #quoteRejectV2ReturnBitfield7()}
     */
    public boolean quoteRejectV2ReturnBitfield7QuoteRejectV2ReturnBitfield7LargeSize() {
        return ((quoteRejectV2ReturnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #quoteRejectV2ReturnBitfield7()}
     */
    public boolean quoteRejectV2ReturnBitfield7QuoteRejectV2ReturnBitfield7LastMkt() {
        return ((quoteRejectV2ReturnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfQuoteRejectV2ReturnBitfield7() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #quoteRejectV2ReturnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasQuoteRejectV2ReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet QuoteRejectV2 byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasQuoteRejectV2ReturnBitfield8()} says it is not on the wire
     */
    public byte quoteRejectV2ReturnBitfield8() {
        if (!hasQuoteRejectV2ReturnBitfield8()) {
            throw new IllegalStateException("Quote Reject V 2 Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfQuoteRejectV2ReturnBitfield8());
    }

    /**
     * Quote Reject V 2 Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #quoteRejectV2ReturnBitfield8()}
     */
    public boolean quoteRejectV2ReturnBitfield8QuoteRejectV2ReturnBitfield8FeeCode() {
        return (quoteRejectV2ReturnBitfield8() & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #quoteRejectV2ReturnBitfield8()}
     */
    public boolean quoteRejectV2ReturnBitfield8QuoteRejectV2ReturnBitfield8EchoText() {
        return ((quoteRejectV2ReturnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #quoteRejectV2ReturnBitfield8()}
     */
    public boolean quoteRejectV2ReturnBitfield8QuoteRejectV2ReturnBitfield8StopPx() {
        return ((quoteRejectV2ReturnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #quoteRejectV2ReturnBitfield8()}
     */
    public boolean quoteRejectV2ReturnBitfield8QuoteRejectV2ReturnBitfield8RoutingInst() {
        return ((quoteRejectV2ReturnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #quoteRejectV2ReturnBitfield8()}
     */
    public boolean quoteRejectV2ReturnBitfield8QuoteRejectV2ReturnBitfield8RoutStrategy() {
        return ((quoteRejectV2ReturnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #quoteRejectV2ReturnBitfield8()}
     */
    public boolean quoteRejectV2ReturnBitfield8QuoteRejectV2ReturnBitfield8RouteDeliveryMethod() {
        return ((quoteRejectV2ReturnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #quoteRejectV2ReturnBitfield8()}
     */
    public boolean quoteRejectV2ReturnBitfield8QuoteRejectV2ReturnBitfield8ExDestination() {
        return ((quoteRejectV2ReturnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #quoteRejectV2ReturnBitfield8()}
     */
    public boolean quoteRejectV2ReturnBitfield8QuoteRejectV2ReturnBitfield8TradeReportRefId() {
        return ((quoteRejectV2ReturnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfQuoteRejectV2ReturnBitfield8() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #quoteRejectV2ReturnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasQuoteRejectV2ReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet QuoteRejectV2 byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasQuoteRejectV2ReturnBitfield9()} says it is not on the wire
     */
    public byte quoteRejectV2ReturnBitfield9() {
        if (!hasQuoteRejectV2ReturnBitfield9()) {
            throw new IllegalStateException("Quote Reject V 2 Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfQuoteRejectV2ReturnBitfield9());
    }

    /**
     * Quote Reject V 2 Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #quoteRejectV2ReturnBitfield9()}
     */
    public boolean quoteRejectV2ReturnBitfield9QuoteRejectV2ReturnBitfield9MarketingFeeCode() {
        return (quoteRejectV2ReturnBitfield9() & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #quoteRejectV2ReturnBitfield9()}
     */
    public boolean quoteRejectV2ReturnBitfield9QuoteRejectV2ReturnBitfield9TargetPartyId() {
        return ((quoteRejectV2ReturnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #quoteRejectV2ReturnBitfield9()}
     */
    public boolean quoteRejectV2ReturnBitfield9QuoteRejectV2ReturnBitfield9AuctionId() {
        return ((quoteRejectV2ReturnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #quoteRejectV2ReturnBitfield9()}
     */
    public boolean quoteRejectV2ReturnBitfield9QuoteRejectV2ReturnBitfield9OrderCategory() {
        return ((quoteRejectV2ReturnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #quoteRejectV2ReturnBitfield9()}
     */
    public boolean quoteRejectV2ReturnBitfield9QuoteRejectV2ReturnBitfield9LiquidityProvision() {
        return ((quoteRejectV2ReturnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #quoteRejectV2ReturnBitfield9()}
     */
    public boolean quoteRejectV2ReturnBitfield9QuoteRejectV2ReturnBitfield9CmtaNumber() {
        return ((quoteRejectV2ReturnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #quoteRejectV2ReturnBitfield9()}
     */
    public boolean quoteRejectV2ReturnBitfield9QuoteRejectV2ReturnBitfield9CrossType() {
        return ((quoteRejectV2ReturnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #quoteRejectV2ReturnBitfield9()}
     */
    public boolean quoteRejectV2ReturnBitfield9QuoteRejectV2ReturnBitfield9CrossPrioritization() {
        return ((quoteRejectV2ReturnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfQuoteRejectV2ReturnBitfield9() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield7() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #quoteRejectV2ReturnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasQuoteRejectV2ReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet QuoteRejectV2 byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasQuoteRejectV2ReturnBitfield10()} says it is not on the wire
     */
    public byte quoteRejectV2ReturnBitfield10() {
        if (!hasQuoteRejectV2ReturnBitfield10()) {
            throw new IllegalStateException("Quote Reject V 2 Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfQuoteRejectV2ReturnBitfield10());
    }

    /**
     * Quote Reject V 2 Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #quoteRejectV2ReturnBitfield10()}
     */
    public boolean quoteRejectV2ReturnBitfield10QuoteRejectV2ReturnBitfield10CrossId() {
        return (quoteRejectV2ReturnBitfield10() & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #quoteRejectV2ReturnBitfield10()}
     */
    public boolean quoteRejectV2ReturnBitfield10QuoteRejectV2ReturnBitfield10AllocQty() {
        return ((quoteRejectV2ReturnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #quoteRejectV2ReturnBitfield10()}
     */
    public boolean quoteRejectV2ReturnBitfield10QuoteRejectV2ReturnBitfield10GiveUpFirmId() {
        return ((quoteRejectV2ReturnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 10 Routing Firm Id
     *
     * @return bit 3 of {@link #quoteRejectV2ReturnBitfield10()}
     */
    public boolean quoteRejectV2ReturnBitfield10QuoteRejectV2ReturnBitfield10RoutingFirmId() {
        return ((quoteRejectV2ReturnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #quoteRejectV2ReturnBitfield10()}
     */
    public boolean quoteRejectV2ReturnBitfield10QuoteRejectV2ReturnBitfield10WaiverType() {
        return ((quoteRejectV2ReturnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #quoteRejectV2ReturnBitfield10()}
     */
    public boolean quoteRejectV2ReturnBitfield10QuoteRejectV2ReturnBitfield10CrossExclusionIndicator() {
        return ((quoteRejectV2ReturnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #quoteRejectV2ReturnBitfield10()}
     */
    public boolean quoteRejectV2ReturnBitfield10QuoteRejectV2ReturnBitfield10PriceFormation() {
        return ((quoteRejectV2ReturnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #quoteRejectV2ReturnBitfield10()}
     */
    public boolean quoteRejectV2ReturnBitfield10QuoteRejectV2ReturnBitfield10ClientQualifiedRole() {
        return ((quoteRejectV2ReturnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfQuoteRejectV2ReturnBitfield10() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield7() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield8() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #quoteRejectV2ReturnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasQuoteRejectV2ReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet QuoteRejectV2 byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasQuoteRejectV2ReturnBitfield11()} says it is not on the wire
     */
    public byte quoteRejectV2ReturnBitfield11() {
        if (!hasQuoteRejectV2ReturnBitfield11()) {
            throw new IllegalStateException("Quote Reject V 2 Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfQuoteRejectV2ReturnBitfield11());
    }

    /**
     * Quote Reject V 2 Return Bitfield 11 Client Id
     *
     * @return bit 0 of {@link #quoteRejectV2ReturnBitfield11()}
     */
    public boolean quoteRejectV2ReturnBitfield11QuoteRejectV2ReturnBitfield11ClientId() {
        return (quoteRejectV2ReturnBitfield11() & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #quoteRejectV2ReturnBitfield11()}
     */
    public boolean quoteRejectV2ReturnBitfield11QuoteRejectV2ReturnBitfield11InvestorId() {
        return ((quoteRejectV2ReturnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #quoteRejectV2ReturnBitfield11()}
     */
    public boolean quoteRejectV2ReturnBitfield11QuoteRejectV2ReturnBitfield11ExecutorId() {
        return ((quoteRejectV2ReturnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #quoteRejectV2ReturnBitfield11()}
     */
    public boolean quoteRejectV2ReturnBitfield11QuoteRejectV2ReturnBitfield11OrderOrigination() {
        return ((quoteRejectV2ReturnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 11 Algorithmic Indicator
     *
     * @return bit 4 of {@link #quoteRejectV2ReturnBitfield11()}
     */
    public boolean quoteRejectV2ReturnBitfield11QuoteRejectV2ReturnBitfield11AlgorithmicIndicator() {
        return ((quoteRejectV2ReturnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #quoteRejectV2ReturnBitfield11()}
     */
    public boolean quoteRejectV2ReturnBitfield11QuoteRejectV2ReturnBitfield11DeferralReason() {
        return ((quoteRejectV2ReturnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #quoteRejectV2ReturnBitfield11()}
     */
    public boolean quoteRejectV2ReturnBitfield11QuoteRejectV2ReturnBitfield11InvestorQualifiedRole() {
        return ((quoteRejectV2ReturnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #quoteRejectV2ReturnBitfield11()}
     */
    public boolean quoteRejectV2ReturnBitfield11QuoteRejectV2ReturnBitfield11ExecutorQualifiedRole() {
        return ((quoteRejectV2ReturnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfQuoteRejectV2ReturnBitfield11() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield7() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield8() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield9() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #quoteRejectV2ReturnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasQuoteRejectV2ReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet QuoteRejectV2 byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasQuoteRejectV2ReturnBitfield12()} says it is not on the wire
     */
    public byte quoteRejectV2ReturnBitfield12() {
        if (!hasQuoteRejectV2ReturnBitfield12()) {
            throw new IllegalStateException("Quote Reject V 2 Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfQuoteRejectV2ReturnBitfield12());
    }

    /**
     * Quote Reject V 2 Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #quoteRejectV2ReturnBitfield12()}
     */
    public boolean quoteRejectV2ReturnBitfield12QuoteRejectV2ReturnBitfield12CtiCode() {
        return (quoteRejectV2ReturnBitfield12() & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #quoteRejectV2ReturnBitfield12()}
     */
    public boolean quoteRejectV2ReturnBitfield12QuoteRejectV2ReturnBitfield12ManualOrderIndicator() {
        return ((quoteRejectV2ReturnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 12 Operator Id
     *
     * @return bit 2 of {@link #quoteRejectV2ReturnBitfield12()}
     */
    public boolean quoteRejectV2ReturnBitfield12QuoteRejectV2ReturnBitfield12OperatorId() {
        return ((quoteRejectV2ReturnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #quoteRejectV2ReturnBitfield12()}
     */
    public boolean quoteRejectV2ReturnBitfield12QuoteRejectV2ReturnBitfield12TradeDate() {
        return ((quoteRejectV2ReturnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #quoteRejectV2ReturnBitfield12()}
     */
    public boolean quoteRejectV2ReturnBitfield12QuoteRejectV2ReturnBitfield12ClearingPrice() {
        return ((quoteRejectV2ReturnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #quoteRejectV2ReturnBitfield12()}
     */
    public boolean quoteRejectV2ReturnBitfield12QuoteRejectV2ReturnBitfield12ClearingSize() {
        return ((quoteRejectV2ReturnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #quoteRejectV2ReturnBitfield12()}
     */
    public boolean quoteRejectV2ReturnBitfield12QuoteRejectV2ReturnBitfield12ClearingSymbol() {
        return ((quoteRejectV2ReturnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 12 Clearing Optional Data
     *
     * @return bit 7 of {@link #quoteRejectV2ReturnBitfield12()}
     */
    public boolean quoteRejectV2ReturnBitfield12QuoteRejectV2ReturnBitfield12ClearingOptionalData() {
        return ((quoteRejectV2ReturnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfQuoteRejectV2ReturnBitfield12() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield7() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield8() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield9() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield10() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #quoteRejectV2ReturnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasQuoteRejectV2ReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet QuoteRejectV2 byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasQuoteRejectV2ReturnBitfield13()} says it is not on the wire
     */
    public byte quoteRejectV2ReturnBitfield13() {
        if (!hasQuoteRejectV2ReturnBitfield13()) {
            throw new IllegalStateException("Quote Reject V 2 Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfQuoteRejectV2ReturnBitfield13());
    }

    /**
     * Quote Reject V 2 Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #quoteRejectV2ReturnBitfield13()}
     */
    public boolean quoteRejectV2ReturnBitfield13QuoteRejectV2ReturnBitfield13CumQty() {
        return (quoteRejectV2ReturnBitfield13() & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #quoteRejectV2ReturnBitfield13()}
     */
    public boolean quoteRejectV2ReturnBitfield13QuoteRejectV2ReturnBitfield13DayOrderQty() {
        return ((quoteRejectV2ReturnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #quoteRejectV2ReturnBitfield13()}
     */
    public boolean quoteRejectV2ReturnBitfield13QuoteRejectV2ReturnBitfield13DayCumQty() {
        return ((quoteRejectV2ReturnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #quoteRejectV2ReturnBitfield13()}
     */
    public boolean quoteRejectV2ReturnBitfield13QuoteRejectV2ReturnBitfield13AvgPx() {
        return ((quoteRejectV2ReturnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #quoteRejectV2ReturnBitfield13()}
     */
    public boolean quoteRejectV2ReturnBitfield13QuoteRejectV2ReturnBitfield13DayAvgPx() {
        return ((quoteRejectV2ReturnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #quoteRejectV2ReturnBitfield13()}
     */
    public boolean quoteRejectV2ReturnBitfield13QuoteRejectV2ReturnBitfield13PendingStatus() {
        return ((quoteRejectV2ReturnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #quoteRejectV2ReturnBitfield13()}
     */
    public boolean quoteRejectV2ReturnBitfield13QuoteRejectV2ReturnBitfield13DrillThruProtection() {
        return ((quoteRejectV2ReturnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #quoteRejectV2ReturnBitfield13()}
     */
    public boolean quoteRejectV2ReturnBitfield13QuoteRejectV2ReturnBitfield13MultilegReportingType() {
        return ((quoteRejectV2ReturnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfQuoteRejectV2ReturnBitfield13() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield7() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield8() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield9() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield10() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield11() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #quoteRejectV2ReturnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasQuoteRejectV2ReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet QuoteRejectV2 byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasQuoteRejectV2ReturnBitfield14()} says it is not on the wire
     */
    public byte quoteRejectV2ReturnBitfield14() {
        if (!hasQuoteRejectV2ReturnBitfield14()) {
            throw new IllegalStateException("Quote Reject V 2 Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfQuoteRejectV2ReturnBitfield14());
    }

    /**
     * Quote Reject V 2 Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #quoteRejectV2ReturnBitfield14()}
     */
    public boolean quoteRejectV2ReturnBitfield14QuoteRejectV2ReturnBitfield14LegCfiCode() {
        return (quoteRejectV2ReturnBitfield14() & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #quoteRejectV2ReturnBitfield14()}
     */
    public boolean quoteRejectV2ReturnBitfield14QuoteRejectV2ReturnBitfield14LegMaturityDate() {
        return ((quoteRejectV2ReturnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #quoteRejectV2ReturnBitfield14()}
     */
    public boolean quoteRejectV2ReturnBitfield14QuoteRejectV2ReturnBitfield14LegStrikePrice() {
        return ((quoteRejectV2ReturnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 14 Quote Room Id
     *
     * @return bit 3 of {@link #quoteRejectV2ReturnBitfield14()}
     */
    public boolean quoteRejectV2ReturnBitfield14QuoteRejectV2ReturnBitfield14QuoteRoomId() {
        return ((quoteRejectV2ReturnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #quoteRejectV2ReturnBitfield14()}
     */
    public boolean quoteRejectV2ReturnBitfield14QuoteRejectV2ReturnBitfield14SecondaryExecId() {
        return ((quoteRejectV2ReturnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #quoteRejectV2ReturnBitfield14()}
     */
    public boolean quoteRejectV2ReturnBitfield14QuoteRejectV2ReturnBitfield14UserRequestId() {
        return ((quoteRejectV2ReturnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 14 Username
     *
     * @return bit 6 of {@link #quoteRejectV2ReturnBitfield14()}
     */
    public boolean quoteRejectV2ReturnBitfield14QuoteRejectV2ReturnBitfield14Username() {
        return ((quoteRejectV2ReturnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 14 User Status
     *
     * @return bit 7 of {@link #quoteRejectV2ReturnBitfield14()}
     */
    public boolean quoteRejectV2ReturnBitfield14QuoteRejectV2ReturnBitfield14UserStatus() {
        return ((quoteRejectV2ReturnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfQuoteRejectV2ReturnBitfield14() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield7() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield8() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield9() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield10() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield11() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield12() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #quoteRejectV2ReturnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasQuoteRejectV2ReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet QuoteRejectV2 byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasQuoteRejectV2ReturnBitfield15()} says it is not on the wire
     */
    public byte quoteRejectV2ReturnBitfield15() {
        if (!hasQuoteRejectV2ReturnBitfield15()) {
            throw new IllegalStateException("Quote Reject V 2 Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfQuoteRejectV2ReturnBitfield15());
    }

    /**
     * Quote Reject V 2 Return Bitfield 15 Trade Reporting Indicator
     *
     * @return bit 0 of {@link #quoteRejectV2ReturnBitfield15()}
     */
    public boolean quoteRejectV2ReturnBitfield15QuoteRejectV2ReturnBitfield15TradeReportingIndicator() {
        return (quoteRejectV2ReturnBitfield15() & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #quoteRejectV2ReturnBitfield15()}
     */
    public boolean quoteRejectV2ReturnBitfield15QuoteRejectV2ReturnBitfield15EquityPartyId() {
        return ((quoteRejectV2ReturnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #quoteRejectV2ReturnBitfield15()}
     */
    public boolean quoteRejectV2ReturnBitfield15QuoteRejectV2ReturnBitfield15EquityNbboProtect() {
        return ((quoteRejectV2ReturnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #quoteRejectV2ReturnBitfield15()}
     */
    public boolean quoteRejectV2ReturnBitfield15QuoteRejectV2ReturnBitfield15MassCancelId() {
        return ((quoteRejectV2ReturnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #quoteRejectV2ReturnBitfield15()}
     */
    public boolean quoteRejectV2ReturnBitfield15QuoteRejectV2ReturnBitfield15TradePublishInd() {
        return ((quoteRejectV2ReturnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #quoteRejectV2ReturnBitfield15()}
     */
    public boolean quoteRejectV2ReturnBitfield15QuoteRejectV2ReturnBitfield15ReportTime() {
        return ((quoteRejectV2ReturnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #quoteRejectV2ReturnBitfield15()}
     */
    public boolean quoteRejectV2ReturnBitfield15QuoteRejectV2ReturnBitfield15LegSymbolSfx() {
        return ((quoteRejectV2ReturnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #quoteRejectV2ReturnBitfield15()}
     */
    public boolean quoteRejectV2ReturnBitfield15QuoteRejectV2ReturnBitfield15ClientIdAttr() {
        return ((quoteRejectV2ReturnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfQuoteRejectV2ReturnBitfield15() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield7() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield8() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield9() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield10() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield11() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield12() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield13() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #quoteRejectV2ReturnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasQuoteRejectV2ReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet QuoteRejectV2 byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasQuoteRejectV2ReturnBitfield16()} says it is not on the wire
     */
    public byte quoteRejectV2ReturnBitfield16() {
        if (!hasQuoteRejectV2ReturnBitfield16()) {
            throw new IllegalStateException("Quote Reject V 2 Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfQuoteRejectV2ReturnBitfield16());
    }

    /**
     * Quote Reject V 2 Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #quoteRejectV2ReturnBitfield16()}
     */
    public boolean quoteRejectV2ReturnBitfield16QuoteRejectV2ReturnBitfield16FrequentTraderId() {
        return (quoteRejectV2ReturnBitfield16() & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #quoteRejectV2ReturnBitfield16()}
     */
    public boolean quoteRejectV2ReturnBitfield16QuoteRejectV2ReturnBitfield16SessionEligibility() {
        return ((quoteRejectV2ReturnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #quoteRejectV2ReturnBitfield16()}
     */
    public boolean quoteRejectV2ReturnBitfield16QuoteRejectV2ReturnBitfield16ComboOrder() {
        return ((quoteRejectV2ReturnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 16 Compression
     *
     * @return bit 3 of {@link #quoteRejectV2ReturnBitfield16()}
     */
    public boolean quoteRejectV2ReturnBitfield16QuoteRejectV2ReturnBitfield16Compression() {
        return ((quoteRejectV2ReturnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #quoteRejectV2ReturnBitfield16()}
     */
    public boolean quoteRejectV2ReturnBitfield16QuoteRejectV2ReturnBitfield16FloorDestination() {
        return ((quoteRejectV2ReturnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #quoteRejectV2ReturnBitfield16()}
     */
    public boolean quoteRejectV2ReturnBitfield16QuoteRejectV2ReturnBitfield16FloorRoutingInst() {
        return ((quoteRejectV2ReturnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 16 Multi Class Spread
     *
     * @return bit 6 of {@link #quoteRejectV2ReturnBitfield16()}
     */
    public boolean quoteRejectV2ReturnBitfield16QuoteRejectV2ReturnBitfield16MultiClassSpread() {
        return ((quoteRejectV2ReturnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #quoteRejectV2ReturnBitfield16()}
     */
    public boolean quoteRejectV2ReturnBitfield16QuoteRejectV2ReturnBitfield16OrderOrigin() {
        return ((quoteRejectV2ReturnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfQuoteRejectV2ReturnBitfield16() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield7() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield8() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield9() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield10() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield11() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield12() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield13() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield14() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #quoteRejectV2ReturnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasQuoteRejectV2ReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet QuoteRejectV2 byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasQuoteRejectV2ReturnBitfield17()} says it is not on the wire
     */
    public byte quoteRejectV2ReturnBitfield17() {
        if (!hasQuoteRejectV2ReturnBitfield17()) {
            throw new IllegalStateException("Quote Reject V 2 Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfQuoteRejectV2ReturnBitfield17());
    }

    /**
     * Quote Reject V 2 Return Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #quoteRejectV2ReturnBitfield17()}
     */
    public boolean quoteRejectV2ReturnBitfield17QuoteRejectV2ReturnBitfield17PriceType() {
        return (quoteRejectV2ReturnBitfield17() & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #quoteRejectV2ReturnBitfield17()}
     */
    public boolean quoteRejectV2ReturnBitfield17QuoteRejectV2ReturnBitfield17StrategyId() {
        return ((quoteRejectV2ReturnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #quoteRejectV2ReturnBitfield17()}
     */
    public boolean quoteRejectV2ReturnBitfield17QuoteRejectV2ReturnBitfield17TradingSessionId() {
        return ((quoteRejectV2ReturnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #quoteRejectV2ReturnBitfield17()}
     */
    public boolean quoteRejectV2ReturnBitfield17QuoteRejectV2ReturnBitfield17TradeThroughAlertType() {
        return ((quoteRejectV2ReturnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #quoteRejectV2ReturnBitfield17()}
     */
    public boolean quoteRejectV2ReturnBitfield17QuoteRejectV2ReturnBitfield17SenderLocationId() {
        return ((quoteRejectV2ReturnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #quoteRejectV2ReturnBitfield17()}
     */
    public boolean quoteRejectV2ReturnBitfield17QuoteRejectV2ReturnBitfield17FloorTraderAcronym() {
        return ((quoteRejectV2ReturnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #quoteRejectV2ReturnBitfield17()}
     */
    public boolean quoteRejectV2ReturnBitfield17QuoteRejectV2ReturnBitfield17ExecLegCfiCode() {
        return ((quoteRejectV2ReturnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #quoteRejectV2ReturnBitfield17()}
     */
    public boolean quoteRejectV2ReturnBitfield17QuoteRejectV2ReturnBitfield17CustOrderHandlingInst() {
        return ((quoteRejectV2ReturnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfQuoteRejectV2ReturnBitfield17() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield7() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield8() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield9() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield10() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield11() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield12() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield13() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield14() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield15() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #quoteRejectV2ReturnBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasQuoteRejectV2ReturnBitfield18() {
        return numberOfReturnBitfields() >= 18L;
    }

    /**
     * BitSet QuoteRejectV2 byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasQuoteRejectV2ReturnBitfield18()} says it is not on the wire
     */
    public byte quoteRejectV2ReturnBitfield18() {
        if (!hasQuoteRejectV2ReturnBitfield18()) {
            throw new IllegalStateException("Quote Reject V 2 Return Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfQuoteRejectV2ReturnBitfield18());
    }

    /**
     * Quote Reject V 2 Return Bitfield 18 Account Type
     *
     * @return bit 0 of {@link #quoteRejectV2ReturnBitfield18()}
     */
    public boolean quoteRejectV2ReturnBitfield18QuoteRejectV2ReturnBitfield18AccountType() {
        return (quoteRejectV2ReturnBitfield18() & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #quoteRejectV2ReturnBitfield18()}
     */
    public boolean quoteRejectV2ReturnBitfield18QuoteRejectV2ReturnBitfield18CrossInitiator() {
        return ((quoteRejectV2ReturnBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #quoteRejectV2ReturnBitfield18()}
     */
    public boolean quoteRejectV2ReturnBitfield18QuoteRejectV2ReturnBitfield18Subreason() {
        return ((quoteRejectV2ReturnBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 18 Cross Trade Flag
     *
     * @return bit 3 of {@link #quoteRejectV2ReturnBitfield18()}
     */
    public boolean quoteRejectV2ReturnBitfield18QuoteRejectV2ReturnBitfield18CrossTradeFlag() {
        return ((quoteRejectV2ReturnBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 18 Leg Price
     *
     * @return bit 4 of {@link #quoteRejectV2ReturnBitfield18()}
     */
    public boolean quoteRejectV2ReturnBitfield18QuoteRejectV2ReturnBitfield18LegPrice() {
        return ((quoteRejectV2ReturnBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 18 Held Indicator
     *
     * @return bit 5 of {@link #quoteRejectV2ReturnBitfield18()}
     */
    public boolean quoteRejectV2ReturnBitfield18QuoteRejectV2ReturnBitfield18HeldIndicator() {
        return ((quoteRejectV2ReturnBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 18 Locate Broker
     *
     * @return bit 6 of {@link #quoteRejectV2ReturnBitfield18()}
     */
    public boolean quoteRejectV2ReturnBitfield18QuoteRejectV2ReturnBitfield18LocateBroker() {
        return ((quoteRejectV2ReturnBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 18 Multi Juris Reporting Ind
     *
     * @return bit 7 of {@link #quoteRejectV2ReturnBitfield18()}
     */
    public boolean quoteRejectV2ReturnBitfield18QuoteRejectV2ReturnBitfield18MultiJurisReportingInd() {
        return ((quoteRejectV2ReturnBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfQuoteRejectV2ReturnBitfield18() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield7() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield8() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield9() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield10() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield11() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield12() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield13() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield14() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield15() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield16() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #quoteRejectV2ReturnBitfield19()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasQuoteRejectV2ReturnBitfield19() {
        return numberOfReturnBitfields() >= 19L;
    }

    /**
     * BitSet QuoteRejectV2 byte 19.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasQuoteRejectV2ReturnBitfield19()} says it is not on the wire
     */
    public byte quoteRejectV2ReturnBitfield19() {
        if (!hasQuoteRejectV2ReturnBitfield19()) {
            throw new IllegalStateException("Quote Reject V 2 Return Bitfield 19 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfQuoteRejectV2ReturnBitfield19());
    }

    /**
     * Quote Reject V 2 Return Bitfield 19 Reserved 1
     *
     * @return bit 0 of {@link #quoteRejectV2ReturnBitfield19()}
     */
    public boolean quoteRejectV2ReturnBitfield19QuoteRejectV2ReturnBitfield19Reserved1() {
        return (quoteRejectV2ReturnBitfield19() & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 19 Reserved 2
     *
     * @return bit 1 of {@link #quoteRejectV2ReturnBitfield19()}
     */
    public boolean quoteRejectV2ReturnBitfield19QuoteRejectV2ReturnBitfield19Reserved2() {
        return ((quoteRejectV2ReturnBitfield19() >>> 1) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 19 Reserved 4
     *
     * @return bit 2 of {@link #quoteRejectV2ReturnBitfield19()}
     */
    public boolean quoteRejectV2ReturnBitfield19QuoteRejectV2ReturnBitfield19Reserved4() {
        return ((quoteRejectV2ReturnBitfield19() >>> 2) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 19 Reserved 8
     *
     * @return bit 3 of {@link #quoteRejectV2ReturnBitfield19()}
     */
    public boolean quoteRejectV2ReturnBitfield19QuoteRejectV2ReturnBitfield19Reserved8() {
        return ((quoteRejectV2ReturnBitfield19() >>> 3) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 19 Intra Firm Trade Ind
     *
     * @return bit 4 of {@link #quoteRejectV2ReturnBitfield19()}
     */
    public boolean quoteRejectV2ReturnBitfield19QuoteRejectV2ReturnBitfield19IntraFirmTradeInd() {
        return ((quoteRejectV2ReturnBitfield19() >>> 4) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 19 Reserved 32
     *
     * @return bit 5 of {@link #quoteRejectV2ReturnBitfield19()}
     */
    public boolean quoteRejectV2ReturnBitfield19QuoteRejectV2ReturnBitfield19Reserved32() {
        return ((quoteRejectV2ReturnBitfield19() >>> 5) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 19 Reserved 64
     *
     * @return bit 6 of {@link #quoteRejectV2ReturnBitfield19()}
     */
    public boolean quoteRejectV2ReturnBitfield19QuoteRejectV2ReturnBitfield19Reserved64() {
        return ((quoteRejectV2ReturnBitfield19() >>> 6) & 1L) != 0L;
    }

    /**
     * Quote Reject V 2 Return Bitfield 19 Reserved 128
     *
     * @return bit 7 of {@link #quoteRejectV2ReturnBitfield19()}
     */
    public boolean quoteRejectV2ReturnBitfield19QuoteRejectV2ReturnBitfield19Reserved128() {
        return ((quoteRejectV2ReturnBitfield19() >>> 7) & 1L) != 0L;
    }

    private int offsetOfQuoteRejectV2ReturnBitfield19() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield7() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield8() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield9() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield10() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield11() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield12() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield13() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield14() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield15() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield16() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield17() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield18() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbol()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbol() {
        return (numberOfReturnBitfields() >= 2L) && (hasQuoteRejectV2ReturnBitfield2() && quoteRejectV2ReturnBitfield2QuoteRejectV2ReturnBitfield2Symbol());
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSymbol()} says it is not on the wire
     */
    public TextView symbol() {
        if (!hasSymbol()) {
            throw new IllegalStateException("Symbol is not on the wire");
        }
        return symbolView.wrap(buffer, offset + offsetOfSymbol());
    }

    /**
     * Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasSymbol()} says it is not on the wire
     */
    public long symbolRaw() {
        if (!hasSymbol()) {
            throw new IllegalStateException("Symbol is not on the wire");
        }
        return Codec.getLongBE(buffer, offset + offsetOfSymbol());
    }

    private int offsetOfSymbol() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield7() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield8() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield9() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield10() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield11() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield12() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield13() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield14() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield15() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield16() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield17() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield18() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield19() ? 1 : 0);
    }

    /**
     * Gets whether {@link #currency()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCurrency() {
        return (numberOfReturnBitfields() >= 2L) && (hasQuoteRejectV2ReturnBitfield2() && quoteRejectV2ReturnBitfield2QuoteRejectV2ReturnBitfield2Currency());
    }

    /**
     * Currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasCurrency()} says it is not on the wire
     */
    public TextView currency() {
        if (!hasCurrency()) {
            throw new IllegalStateException("Currency is not on the wire");
        }
        return currencyView.wrap(buffer, offset + offsetOfCurrency());
    }

    /**
     * Currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasCurrency()} says it is not on the wire
     */
    public long currencyRaw() {
        if (!hasCurrency()) {
            throw new IllegalStateException("Currency is not on the wire");
        }
        return Codec.getUnsigned3BE(buffer, offset + offsetOfCurrency());
    }

    private int offsetOfCurrency() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield7() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield8() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield9() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield10() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield11() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield12() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield13() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield14() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield15() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield16() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield17() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield18() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield19() ? 1 : 0) + (hasSymbol() ? 8 : 0);
    }

    /**
     * Gets whether {@link #idSource()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasIdSource() {
        return (numberOfReturnBitfields() >= 2L) && (hasQuoteRejectV2ReturnBitfield2() && quoteRejectV2ReturnBitfield2QuoteRejectV2ReturnBitfield2IdSource());
    }

    /**
     * Id Source
     *
     * @return the value, or null when the protocol declares none for {@link #idSourceRaw()}
     * @throws IllegalStateException when {@link #hasIdSource()} says it is not on the wire
     */
    public IdSource idSource() {
        return IdSource.get(idSourceRaw());
    }

    /**
     * Id Source
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasIdSource()} says it is not on the wire
     */
    public char idSourceRaw() {
        if (!hasIdSource()) {
            throw new IllegalStateException("Id Source is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfIdSource()) & 0xFF);
    }

    private int offsetOfIdSource() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield7() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield8() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield9() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield10() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield11() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield12() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield13() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield14() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield15() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield16() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield17() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield18() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield19() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0);
    }

    /**
     * Gets whether {@link #securityId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecurityId() {
        return (numberOfReturnBitfields() >= 2L) && (hasQuoteRejectV2ReturnBitfield2() && quoteRejectV2ReturnBitfield2QuoteRejectV2ReturnBitfield2SecurityId());
    }

    /**
     * Security Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSecurityId()} says it is not on the wire
     */
    public TextView securityId() {
        if (!hasSecurityId()) {
            throw new IllegalStateException("Security Id is not on the wire");
        }
        return securityIdView.wrap(buffer, offset + offsetOfSecurityId());
    }

    private int offsetOfSecurityId() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield7() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield8() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield9() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield10() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield11() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield12() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield13() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield14() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield15() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield16() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield17() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield18() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield19() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0);
    }

    /**
     * Gets whether {@link #securityExchange()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecurityExchange() {
        return (numberOfReturnBitfields() >= 2L) && (hasQuoteRejectV2ReturnBitfield2() && quoteRejectV2ReturnBitfield2QuoteRejectV2ReturnBitfield2SecurityExchange());
    }

    /**
     * Security Exchange
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSecurityExchange()} says it is not on the wire
     */
    public TextView securityExchange() {
        if (!hasSecurityExchange()) {
            throw new IllegalStateException("Security Exchange is not on the wire");
        }
        return securityExchangeView.wrap(buffer, offset + offsetOfSecurityExchange());
    }

    /**
     * Security Exchange
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasSecurityExchange()} says it is not on the wire
     */
    public long securityExchangeRaw() {
        if (!hasSecurityExchange()) {
            throw new IllegalStateException("Security Exchange is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfSecurityExchange()) & 0xFFFFFFFFL);
    }

    private int offsetOfSecurityExchange() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield7() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield8() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield9() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield10() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield11() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield12() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield13() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield14() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield15() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield16() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield17() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield18() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield19() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfReturnBitfields() >= 2L) && (hasQuoteRejectV2ReturnBitfield2() && quoteRejectV2ReturnBitfield2QuoteRejectV2ReturnBitfield2Capacity());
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
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield7() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield8() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield9() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield10() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield11() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield12() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield13() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield14() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield15() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield16() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield17() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield18() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield19() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfReturnBitfields() >= 3L) && (hasQuoteRejectV2ReturnBitfield3() && quoteRejectV2ReturnBitfield3QuoteRejectV2ReturnBitfield3ClearingFirm());
    }

    /**
     * Clearing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasClearingFirm()} says it is not on the wire
     */
    public TextView clearingFirm() {
        if (!hasClearingFirm()) {
            throw new IllegalStateException("Clearing Firm is not on the wire");
        }
        return clearingFirmView.wrap(buffer, offset + offsetOfClearingFirm());
    }

    /**
     * Clearing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasClearingFirm()} says it is not on the wire
     */
    public long clearingFirmRaw() {
        if (!hasClearingFirm()) {
            throw new IllegalStateException("Clearing Firm is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfClearingFirm()) & 0xFFFFFFFFL);
    }

    private int offsetOfClearingFirm() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield7() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield8() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield9() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield10() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield11() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield12() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield13() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield14() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield15() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield16() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield17() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield18() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield19() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #bidPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasBidPx() {
        return (numberOfReturnBitfields() >= 7L) && (hasQuoteRejectV2ReturnBitfield7() && quoteRejectV2ReturnBitfield7QuoteRejectV2ReturnBitfield7Bid());
    }

    /**
     * Bid Px
     *
     * @return the raw integer, the value times ten to the power of BID_PX_DECIMALS
     * @throws IllegalStateException when {@link #hasBidPx()} says it is not on the wire
     */
    public long bidPx() {
        if (!hasBidPx()) {
            throw new IllegalStateException("Bid Px is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfBidPx());
    }

    private int offsetOfBidPx() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield7() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield8() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield9() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield10() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield11() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield12() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield13() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield14() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield15() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield16() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield17() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield18() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield19() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #bidSize()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasBidSize() {
        return (numberOfReturnBitfields() >= 7L) && (hasQuoteRejectV2ReturnBitfield7() && quoteRejectV2ReturnBitfield7QuoteRejectV2ReturnBitfield7Bid());
    }

    /**
     * Bid Size
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasBidSize()} says it is not on the wire
     */
    public long bidSize() {
        if (!hasBidSize()) {
            throw new IllegalStateException("Bid Size is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfBidSize()) & 0xFFFFFFFFL;
    }

    private int offsetOfBidSize() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield7() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield8() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield9() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield10() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield11() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield12() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield13() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield14() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield15() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield16() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield17() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield18() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield19() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasBidPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #offerPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOfferPx() {
        return (numberOfReturnBitfields() >= 7L) && (hasQuoteRejectV2ReturnBitfield7() && quoteRejectV2ReturnBitfield7QuoteRejectV2ReturnBitfield7Offer());
    }

    /**
     * Offer Px
     *
     * @return the raw integer, the value times ten to the power of OFFER_PX_DECIMALS
     * @throws IllegalStateException when {@link #hasOfferPx()} says it is not on the wire
     */
    public long offerPx() {
        if (!hasOfferPx()) {
            throw new IllegalStateException("Offer Px is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfOfferPx());
    }

    private int offsetOfOfferPx() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield7() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield8() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield9() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield10() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield11() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield12() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield13() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield14() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield15() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield16() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield17() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield18() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield19() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasBidPx() ? 8 : 0) + (hasBidSize() ? 4 : 0);
    }

    /**
     * Gets whether {@link #offerSize()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOfferSize() {
        return (numberOfReturnBitfields() >= 7L) && (hasQuoteRejectV2ReturnBitfield7() && quoteRejectV2ReturnBitfield7QuoteRejectV2ReturnBitfield7Offer());
    }

    /**
     * Offer Size
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasOfferSize()} says it is not on the wire
     */
    public long offerSize() {
        if (!hasOfferSize()) {
            throw new IllegalStateException("Offer Size is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfOfferSize()) & 0xFFFFFFFFL;
    }

    private int offsetOfOfferSize() {
        return 83 + (hasQuoteRejectV2ReturnBitfield1() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield2() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield3() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield4() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield5() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield6() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield7() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield8() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield9() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield10() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield11() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield12() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield13() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield14() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield15() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield16() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield17() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield18() ? 1 : 0) + (hasQuoteRejectV2ReturnBitfield19() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasBidPx() ? 8 : 0) + (hasBidSize() ? 4 : 0) + (hasOfferPx() ? 8 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("quoteId=").append(quoteId());
        Reason reason = reason();
        if (reason == null) {
            builder.append(", reason=").append(reasonRaw());
        }
        else {
            builder.append(", reason=").append(reason.name());
        }
        builder.append(", text=").append(text());
        builder.append(", numberOfReturnBitfields=").append(numberOfReturnBitfields());
        if (hasQuoteRejectV2ReturnBitfield1()) {
            builder.append(", quoteRejectV2ReturnBitfield1=").append(quoteRejectV2ReturnBitfield1());
        }
        if (hasQuoteRejectV2ReturnBitfield2()) {
            builder.append(", quoteRejectV2ReturnBitfield2=").append(quoteRejectV2ReturnBitfield2());
        }
        if (hasQuoteRejectV2ReturnBitfield3()) {
            builder.append(", quoteRejectV2ReturnBitfield3=").append(quoteRejectV2ReturnBitfield3());
        }
        if (hasQuoteRejectV2ReturnBitfield4()) {
            builder.append(", quoteRejectV2ReturnBitfield4=").append(quoteRejectV2ReturnBitfield4());
        }
        if (hasQuoteRejectV2ReturnBitfield5()) {
            builder.append(", quoteRejectV2ReturnBitfield5=").append(quoteRejectV2ReturnBitfield5());
        }
        if (hasQuoteRejectV2ReturnBitfield6()) {
            builder.append(", quoteRejectV2ReturnBitfield6=").append(quoteRejectV2ReturnBitfield6());
        }
        if (hasQuoteRejectV2ReturnBitfield7()) {
            builder.append(", quoteRejectV2ReturnBitfield7=").append(quoteRejectV2ReturnBitfield7());
        }
        if (hasQuoteRejectV2ReturnBitfield8()) {
            builder.append(", quoteRejectV2ReturnBitfield8=").append(quoteRejectV2ReturnBitfield8());
        }
        if (hasQuoteRejectV2ReturnBitfield9()) {
            builder.append(", quoteRejectV2ReturnBitfield9=").append(quoteRejectV2ReturnBitfield9());
        }
        if (hasQuoteRejectV2ReturnBitfield10()) {
            builder.append(", quoteRejectV2ReturnBitfield10=").append(quoteRejectV2ReturnBitfield10());
        }
        if (hasQuoteRejectV2ReturnBitfield11()) {
            builder.append(", quoteRejectV2ReturnBitfield11=").append(quoteRejectV2ReturnBitfield11());
        }
        if (hasQuoteRejectV2ReturnBitfield12()) {
            builder.append(", quoteRejectV2ReturnBitfield12=").append(quoteRejectV2ReturnBitfield12());
        }
        if (hasQuoteRejectV2ReturnBitfield13()) {
            builder.append(", quoteRejectV2ReturnBitfield13=").append(quoteRejectV2ReturnBitfield13());
        }
        if (hasQuoteRejectV2ReturnBitfield14()) {
            builder.append(", quoteRejectV2ReturnBitfield14=").append(quoteRejectV2ReturnBitfield14());
        }
        if (hasQuoteRejectV2ReturnBitfield15()) {
            builder.append(", quoteRejectV2ReturnBitfield15=").append(quoteRejectV2ReturnBitfield15());
        }
        if (hasQuoteRejectV2ReturnBitfield16()) {
            builder.append(", quoteRejectV2ReturnBitfield16=").append(quoteRejectV2ReturnBitfield16());
        }
        if (hasQuoteRejectV2ReturnBitfield17()) {
            builder.append(", quoteRejectV2ReturnBitfield17=").append(quoteRejectV2ReturnBitfield17());
        }
        if (hasQuoteRejectV2ReturnBitfield18()) {
            builder.append(", quoteRejectV2ReturnBitfield18=").append(quoteRejectV2ReturnBitfield18());
        }
        if (hasQuoteRejectV2ReturnBitfield19()) {
            builder.append(", quoteRejectV2ReturnBitfield19=").append(quoteRejectV2ReturnBitfield19());
        }
        if (hasSymbol()) {
            builder.append(", symbol=").append(symbol());
        }
        if (hasCurrency()) {
            builder.append(", currency=").append(currency());
        }
        if (hasIdSource()) {
            IdSource idSource = idSource();
            if (idSource == null) {
                builder.append(", idSource=").append(idSourceRaw());
            }
            else {
                builder.append(", idSource=").append(idSource.name());
            }
        }
        if (hasSecurityId()) {
            builder.append(", securityId=").append(securityId());
        }
        if (hasSecurityExchange()) {
            builder.append(", securityExchange=").append(securityExchange());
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
        if (hasClearingFirm()) {
            builder.append(", clearingFirm=").append(clearingFirm());
        }
        if (hasBidPx()) {
            builder.append(", bidPx=").append(bidPx());
        }
        if (hasBidSize()) {
            builder.append(", bidSize=").append(bidSize());
        }
        if (hasOfferPx()) {
            builder.append(", offerPx=").append(offerPx());
        }
        if (hasOfferSize()) {
            builder.append(", offerSize=").append(offerSize());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
