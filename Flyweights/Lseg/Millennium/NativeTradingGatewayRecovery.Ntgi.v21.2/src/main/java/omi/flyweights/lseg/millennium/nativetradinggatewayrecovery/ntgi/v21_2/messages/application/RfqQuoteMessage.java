package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.messages.application;

import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.AutoCancel;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.Capacity;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.ClearingAccount;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.ClientId;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.ExecutingTrader;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.InvestmentDecisionMaker;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.types.Codec;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.types.Flyweight;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.types.Message;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.types.TextView;

/**
 * Represents the RfqQuoteMessage message from the NativeTradingGatewayRecovery protocol.
 *
 * <p>
 * Carries an RFQ Quote. Sent by the Market Maker to accept an RFQ, and by the server to deliver the quote to the Requester.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RfqQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Rfq Quote Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 126;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 0;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 1;

    /**
     * Where {@link #quoteMsgId()} starts, from the message's start.
     */
    public static final int QUOTE_MSG_ID_OFFSET = 5;

    /**
     * Where {@link #rfqId()} starts, from the message's start.
     */
    public static final int RFQ_ID_OFFSET = 25;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 35;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 39;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 8;

    /**
     * Where {@link #bidQuantity()} starts, from the message's start.
     */
    public static final int BID_QUANTITY_OFFSET = 47;

    /**
     * Where {@link #offerPrice()} starts, from the message's start.
     */
    public static final int OFFER_PRICE_OFFSET = 51;

    /**
     * The decimal places of {@link #offerPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PRICE_DECIMALS = 8;

    /**
     * Where {@link #offerQuantity()} starts, from the message's start.
     */
    public static final int OFFER_QUANTITY_OFFSET = 59;

    /**
     * Where {@link #autoCancel()} starts, from the message's start.
     */
    public static final int AUTO_CANCEL_OFFSET = 63;

    /**
     * Where {@link #marketMaker()} starts, from the message's start.
     */
    public static final int MARKET_MAKER_OFFSET = 64;

    /**
     * Where {@link #marketMakerFirm()} starts, from the message's start.
     */
    public static final int MARKET_MAKER_FIRM_OFFSET = 75;

    /**
     * Where {@link #bidId()} starts, from the message's start.
     */
    public static final int BID_ID_OFFSET = 86;

    /**
     * Where {@link #offerId()} starts, from the message's start.
     */
    public static final int OFFER_ID_OFFSET = 98;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 110;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 111;

    /**
     * Where {@link #clientId()} starts, from the message's start.
     */
    public static final int CLIENT_ID_OFFSET = 112;

    /**
     * Where {@link #investmentDecisionMaker()} starts, from the message's start.
     */
    public static final int INVESTMENT_DECISION_MAKER_OFFSET = 116;

    /**
     * Where {@link #executingTrader()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_OFFSET = 120;

    /**
     * Where {@link #miFidFlags()} starts, from the message's start.
     */
    public static final int MI_FID_FLAGS_OFFSET = 124;

    /**
     * Where {@link #partyRoleQualifiers()} starts, from the message's start.
     */
    public static final int PARTY_ROLE_QUALIFIERS_OFFSET = 125;

    private final TextView quoteMsgIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView rfqIdView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView marketMakerView = new TextView(11, (byte) '\u0000', false, true);

    private final TextView marketMakerFirmView = new TextView(11, (byte) '\u0000', false, true);

    private final TextView bidIdView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView offerIdView = new TextView(12, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RfqQuoteMessage() {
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
     * The server will stamp the identifier of the matching partition for the instrument
     *
     * @return the value
     */
    public short partitionId() {
        return (short) (buffer.getByte(offset + PARTITION_ID_OFFSET) & 0xFF);
    }

    /**
     * The server will stamp the message sequence number of the matching partition.
     *
     * @return the value
     */
    public int sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * Identifier specified by the client in the RFQ modification/cancellation/execution request.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteMsgId() {
        return quoteMsgIdView.wrap(buffer, offset + QUOTE_MSG_ID_OFFSET);
    }

    /**
     * The unique identifier of the initial RFQ automatically generated via the server.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rfqId() {
        return rfqIdView.wrap(buffer, offset + RFQ_ID_OFFSET);
    }

    /**
     * Identifier of the instrument the Execution Report is sent for.
     *
     * @return the value
     */
    public int instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * Bid price.
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS
     */
    public long bidPrice() {
        return Codec.getLongLE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * Bid quantity.
     *
     * @return the value
     */
    public int bidQuantity() {
        return Codec.getIntLE(buffer, offset + BID_QUANTITY_OFFSET);
    }

    /**
     * Offer price.
     *
     * @return the raw integer, the value times ten to the power of OFFER_PRICE_DECIMALS
     */
    public long offerPrice() {
        return Codec.getLongLE(buffer, offset + OFFER_PRICE_OFFSET);
    }

    /**
     * Offer quantity.
     *
     * @return the value
     */
    public int offerQuantity() {
        return Codec.getIntLE(buffer, offset + OFFER_QUANTITY_OFFSET);
    }

    /**
     * Value is specified by MM in RFQ Quote.
     *
     * @return the value, or null when the protocol declares none for {@link #autoCancelRaw()}
     */
    public AutoCancel autoCancel() {
        return AutoCancel.get(autoCancelRaw());
    }

    /**
     * Value is specified by MM in RFQ Quote.
     *
     * @return the value as it was sent
     */
    public short autoCancelRaw() {
        return (short) (buffer.getByte(offset + AUTO_CANCEL_OFFSET) & 0xFF);
    }

    /**
     * The Market Maker ID who is the owner of the quote.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketMaker() {
        return marketMakerView.wrap(buffer, offset + MARKET_MAKER_OFFSET);
    }

    /**
     * The Market Makers’ Firm ID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketMakerFirm() {
        return marketMakerFirmView.wrap(buffer, offset + MARKET_MAKER_FIRM_OFFSET);
    }

    /**
     * Unique identifier assigned to the bid side of the quote.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidId() {
        return bidIdView.wrap(buffer, offset + BID_ID_OFFSET);
    }

    /**
     * Unique identifier assigned to the offer side of the quote.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView offerId() {
        return offerIdView.wrap(buffer, offset + OFFER_ID_OFFSET);
    }

    /**
     * Capacity of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Capacity of the order.
     *
     * @return the value as it was sent
     */
    public short capacityRaw() {
        return (short) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Clearing Account Type.
     *
     * @return the value, or null when the protocol declares none for {@link #clearingAccountRaw()}
     */
    public ClearingAccount clearingAccount() {
        return ClearingAccount.get(clearingAccountRaw());
    }

    /**
     * Clearing Account Type.
     *
     * @return the value as it was sent
     */
    public short clearingAccountRaw() {
        return (short) (buffer.getByte(offset + CLEARING_ACCOUNT_OFFSET) & 0xFF);
    }

    /**
     * Identifier of the client.
     *
     * @return the value, or null when the protocol declares none for {@link #clientIdRaw()}
     */
    public ClientId clientId() {
        return ClientId.get(clientIdRaw());
    }

    /**
     * Identifier of the client.
     *
     * @return the value as it was sent
     */
    public long clientIdRaw() {
        return Codec.getIntLE(buffer, offset + CLIENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifier of the trading member/participant who made investment decision.
     *
     * @return the value, or null when the protocol declares none for {@link #investmentDecisionMakerRaw()}
     */
    public InvestmentDecisionMaker investmentDecisionMaker() {
        return InvestmentDecisionMaker.get(investmentDecisionMakerRaw());
    }

    /**
     * Identifier of the trading member/participant who made investment decision.
     *
     * @return the value as it was sent
     */
    public long investmentDecisionMakerRaw() {
        return Codec.getIntLE(buffer, offset + INVESTMENT_DECISION_MAKER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifier of the trading member/participant who made the execution decision.
     *
     * @return the value, or null when the protocol declares none for {@link #executingTraderRaw()}
     */
    public ExecutingTrader executingTrader() {
        return ExecutingTrader.get(executingTraderRaw());
    }

    /**
     * Identifier of the trading member/participant who made the execution decision.
     *
     * @return the value as it was sent
     */
    public long executingTraderRaw() {
        return Codec.getIntLE(buffer, offset + EXECUTING_TRADER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Flags identifying Dea involvement, Algo and liquidity provision activity
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte miFidFlags() {
        return buffer.getByte(offset + MI_FID_FLAGS_OFFSET);
    }

    /**
     * Direct electronic access involvement
     *
     * @return bit 0 of {@link #miFidFlags()}
     */
    public boolean miFidFlagsDeaFlag() {
        return (miFidFlags() & 1L) != 0L;
    }

    /**
     * Liquidity provision activity
     *
     * @return bit 1 of {@link #miFidFlags()}
     */
    public boolean miFidFlagsLiquidityProvision() {
        return ((miFidFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Algorithmic trading activity
     *
     * @return bit 2 of {@link #miFidFlags()}
     */
    public boolean miFidFlagsAlgo() {
        return ((miFidFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Reserved for future use
     *
     * @return bits 3 through 7 of {@link #miFidFlags()}
     */
    public int miFidFlagsReserved() {
        return (int) ((miFidFlags() >>> 3) & 0x1FL);
    }

    /**
     * Further qualification for the Client Id, Investment Decision Maker and Executing Trader identifiers
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte partyRoleQualifiers() {
        return buffer.getByte(offset + PARTY_ROLE_QUALIFIERS_OFFSET);
    }

    /**
     * Qualifies the Client Id short code
     *
     * @return bits 0 through 1 of {@link #partyRoleQualifiers()}
     */
    public int partyRoleQualifiersClientIdQualifier() {
        return (int) (partyRoleQualifiers() & 0x3L);
    }

    /**
     * Qualifies the Investment Decision Maker short code
     *
     * @return bits 2 through 3 of {@link #partyRoleQualifiers()}
     */
    public int partyRoleQualifiersInvestorInformationQualifier() {
        return (int) ((partyRoleQualifiers() >>> 2) & 0x3L);
    }

    /**
     * Qualifies the Executing Trader short code
     *
     * @return bits 4 through 5 of {@link #partyRoleQualifiers()}
     */
    public int partyRoleQualifiersExecutingTraderQualifier() {
        return (int) ((partyRoleQualifiers() >>> 4) & 0x3L);
    }

    /**
     * Reserved for future use
     *
     * @return bits 6 through 7 of {@link #partyRoleQualifiers()}
     */
    public int partyRoleQualifiersReserved() {
        return (int) ((partyRoleQualifiers() >>> 6) & 0x3L);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("partitionId=").append(partitionId());
        builder.append(", sequenceNumber=").append(sequenceNumber());
        builder.append(", quoteMsgId=").append(quoteMsgId());
        builder.append(", rfqId=").append(rfqId());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", bidQuantity=").append(bidQuantity());
        builder.append(", offerPrice=").append(offerPrice());
        builder.append(", offerQuantity=").append(offerQuantity());
        AutoCancel autoCancel = autoCancel();
        if (autoCancel == null) {
            builder.append(", autoCancel=").append(autoCancelRaw());
        }
        else {
            builder.append(", autoCancel=").append(autoCancel.name());
        }
        builder.append(", marketMaker=").append(marketMaker());
        builder.append(", marketMakerFirm=").append(marketMakerFirm());
        builder.append(", bidId=").append(bidId());
        builder.append(", offerId=").append(offerId());
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        ClearingAccount clearingAccount = clearingAccount();
        if (clearingAccount == null) {
            builder.append(", clearingAccount=").append(clearingAccountRaw());
        }
        else {
            builder.append(", clearingAccount=").append(clearingAccount.name());
        }
        ClientId clientId = clientId();
        if (clientId == null) {
            builder.append(", clientId=").append(clientIdRaw());
        }
        else {
            builder.append(", clientId=").append(clientId.name());
        }
        InvestmentDecisionMaker investmentDecisionMaker = investmentDecisionMaker();
        if (investmentDecisionMaker == null) {
            builder.append(", investmentDecisionMaker=").append(investmentDecisionMakerRaw());
        }
        else {
            builder.append(", investmentDecisionMaker=").append(investmentDecisionMaker.name());
        }
        ExecutingTrader executingTrader = executingTrader();
        if (executingTrader == null) {
            builder.append(", executingTrader=").append(executingTraderRaw());
        }
        else {
            builder.append(", executingTrader=").append(executingTrader.name());
        }
        builder.append(", miFidFlags=").append(miFidFlags());
        builder.append(", partyRoleQualifiers=").append(partyRoleQualifiers());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
