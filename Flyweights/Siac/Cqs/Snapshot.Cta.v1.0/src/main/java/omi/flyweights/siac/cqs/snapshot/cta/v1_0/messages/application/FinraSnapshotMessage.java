package omi.flyweights.siac.cqs.snapshot.cta.v1_0.messages.application;

import omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums.FinraBboLuldIndicator;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums.FinraBestBidQuoteCondition;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums.FinraBestOfferQuoteCondition;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums.HaltReason;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums.ParticipantId;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.types.Codec;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.types.Flyweight;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.types.Message;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.types.TextView;

/**
 * Represents the FinraSnapshotMessage message from the Snapshot protocol.
 *
 * <p>
 * The FINRA Snapshot message is a SIP Generated Message used to report FINRA Best Bid and Offer
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FinraSnapshotMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Finra Snapshot Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 64;

    /**
     * Where {@link #participantId()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_OFFSET = 0;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 1;

    /**
     * Where {@link #finraBestBidQuoteCondition()} starts, from the message's start.
     */
    public static final int FINRA_BEST_BID_QUOTE_CONDITION_OFFSET = 12;

    /**
     * Where {@link #finraBestBidPrice()} starts, from the message's start.
     */
    public static final int FINRA_BEST_BID_PRICE_OFFSET = 13;

    /**
     * The decimal places of {@link #finraBestBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FINRA_BEST_BID_PRICE_DECIMALS = 6;

    /**
     * Where {@link #finraBestBidSize()} starts, from the message's start.
     */
    public static final int FINRA_BEST_BID_SIZE_OFFSET = 21;

    /**
     * Where {@link #finraBestBidMarketMakerId()} starts, from the message's start.
     */
    public static final int FINRA_BEST_BID_MARKET_MAKER_ID_OFFSET = 25;

    /**
     * Where {@link #finraBestOfferQuoteCondition()} starts, from the message's start.
     */
    public static final int FINRA_BEST_OFFER_QUOTE_CONDITION_OFFSET = 29;

    /**
     * Where {@link #finraBestOfferPrice()} starts, from the message's start.
     */
    public static final int FINRA_BEST_OFFER_PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #finraBestOfferPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FINRA_BEST_OFFER_PRICE_DECIMALS = 6;

    /**
     * Where {@link #finraBestOfferSize()} starts, from the message's start.
     */
    public static final int FINRA_BEST_OFFER_SIZE_OFFSET = 38;

    /**
     * Where {@link #finraBestOfferMarketMakerId()} starts, from the message's start.
     */
    public static final int FINRA_BEST_OFFER_MARKET_MAKER_ID_OFFSET = 42;

    /**
     * Where {@link #finraBboLuldIndicator()} starts, from the message's start.
     */
    public static final int FINRA_BBO_LULD_INDICATOR_OFFSET = 46;

    /**
     * Where {@link #highIndicationPrice()} starts, from the message's start.
     */
    public static final int HIGH_INDICATION_PRICE_OFFSET = 47;

    /**
     * The decimal places of {@link #highIndicationPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_INDICATION_PRICE_DECIMALS = 6;

    /**
     * Where {@link #lowIndicationPrice()} starts, from the message's start.
     */
    public static final int LOW_INDICATION_PRICE_OFFSET = 55;

    /**
     * The decimal places of {@link #lowIndicationPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_INDICATION_PRICE_DECIMALS = 6;

    /**
     * Where {@link #haltReason()} starts, from the message's start.
     */
    public static final int HALT_REASON_OFFSET = 63;

    private final TextView securitySymbolView = new TextView(11, (byte) ' ', false, true);

    private final TextView finraBestBidMarketMakerIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView finraBestOfferMarketMakerIdView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FinraSnapshotMessage() {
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
     * Participant or Processor that generated the message
     *
     * @return the value, or null when the protocol declares none for {@link #participantIdRaw()}
     */
    public ParticipantId participantId() {
        return ParticipantId.get(participantIdRaw());
    }

    /**
     * Participant or Processor that generated the message
     *
     * @return the value as it was sent
     */
    public char participantIdRaw() {
        return (char) (buffer.getByte(offset + PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * Contains the security symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Contains the FINRA ADF provided FINRA Best Bid Price that is the FINRA Best Bid (FBBO
     *
     * @return the value, or null when the protocol declares none for {@link #finraBestBidQuoteConditionRaw()}
     */
    public FinraBestBidQuoteCondition finraBestBidQuoteCondition() {
        return FinraBestBidQuoteCondition.get(finraBestBidQuoteConditionRaw());
    }

    /**
     * Contains the FINRA ADF provided FINRA Best Bid Price that is the FINRA Best Bid (FBBO
     *
     * @return the value as it was sent
     */
    public char finraBestBidQuoteConditionRaw() {
        return (char) (buffer.getByte(offset + FINRA_BEST_BID_QUOTE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Contains the FINRA ADF provided FINRA Best Bid Price that is the FINRA Best Bid (FBBO
     *
     * @return the raw integer, the value times ten to the power of FINRA_BEST_BID_PRICE_DECIMALS
     */
    public long finraBestBidPrice() {
        return Codec.getLongBE(buffer, offset + FINRA_BEST_BID_PRICE_OFFSET);
    }

    /**
     * Contains the FINRA ADF provided FINRA Best Bid Size associated with the FINRA Best Bid Price that had the FINRA Best Bid
     *
     * @return the value
     */
    public long finraBestBidSize() {
        return Codec.getIntBE(buffer, offset + FINRA_BEST_BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Contains the FINRA ADF provided FINRA Best Bid Market Maker identifier of the Market Maker that had the FINRA Best Bid (FBBO).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView finraBestBidMarketMakerId() {
        return finraBestBidMarketMakerIdView.wrap(buffer, offset + FINRA_BEST_BID_MARKET_MAKER_ID_OFFSET);
    }

    /**
     * Contains the FINRA ADF provided FINRA Best Bid Market Maker identifier of the Market Maker that had the FINRA Best Bid (FBBO).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long finraBestBidMarketMakerIdRaw() {
        return (Codec.getIntBE(buffer, offset + FINRA_BEST_BID_MARKET_MAKER_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Contains the FINRA ADF provided FINRA Best Offer Quote Condition associated with the Best FINRA Offer Price that had the FINRA Best Offer
     *
     * @return the value, or null when the protocol declares none for {@link #finraBestOfferQuoteConditionRaw()}
     */
    public FinraBestOfferQuoteCondition finraBestOfferQuoteCondition() {
        return FinraBestOfferQuoteCondition.get(finraBestOfferQuoteConditionRaw());
    }

    /**
     * Contains the FINRA ADF provided FINRA Best Offer Quote Condition associated with the Best FINRA Offer Price that had the FINRA Best Offer
     *
     * @return the value as it was sent
     */
    public char finraBestOfferQuoteConditionRaw() {
        return (char) (buffer.getByte(offset + FINRA_BEST_OFFER_QUOTE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Contains the FINRAADF provided Best FINRA Offer Price that is the FINRA Best Offer
     *
     * @return the raw integer, the value times ten to the power of FINRA_BEST_OFFER_PRICE_DECIMALS
     */
    public long finraBestOfferPrice() {
        return Codec.getLongBE(buffer, offset + FINRA_BEST_OFFER_PRICE_OFFSET);
    }

    /**
     * Contains the FINRA ADF provided FINRA Best Offer Size associated with the FINRA Best Offer Price that had the FINRA Best Offer
     *
     * @return the value
     */
    public long finraBestOfferSize() {
        return Codec.getIntBE(buffer, offset + FINRA_BEST_OFFER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Contains the FINRA ADF provided FINRA Best Offer Market Maker identifier of the Market Maker that had the FINRA Best Offer
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView finraBestOfferMarketMakerId() {
        return finraBestOfferMarketMakerIdView.wrap(buffer, offset + FINRA_BEST_OFFER_MARKET_MAKER_ID_OFFSET);
    }

    /**
     * Contains the FINRA ADF provided FINRA Best Offer Market Maker identifier of the Market Maker that had the FINRA Best Offer
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long finraBestOfferMarketMakerIdRaw() {
        return (Codec.getIntBE(buffer, offset + FINRA_BEST_OFFER_MARKET_MAKER_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Indicates the affect that the Limit Up-Limit Down Price Bands have on the FINRA Best Bid and FINRA Best Offer
     *
     * @return the value, or null when the protocol declares none for {@link #finraBboLuldIndicatorRaw()}
     */
    public FinraBboLuldIndicator finraBboLuldIndicator() {
        return FinraBboLuldIndicator.get(finraBboLuldIndicatorRaw());
    }

    /**
     * Indicates the affect that the Limit Up-Limit Down Price Bands have on the FINRA Best Bid and FINRA Best Offer
     *
     * @return the value as it was sent
     */
    public char finraBboLuldIndicatorRaw() {
        return (char) (buffer.getByte(offset + FINRA_BBO_LULD_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * The High Indication Price represents an approximation of what the high end ‘Offer’ price of a security's trading range may be.
     *
     * @return the raw integer, the value times ten to the power of HIGH_INDICATION_PRICE_DECIMALS
     */
    public long highIndicationPrice() {
        return Codec.getLongBE(buffer, offset + HIGH_INDICATION_PRICE_OFFSET);
    }

    /**
     * The Low Indication Price represents an approximation of what the low end "Bid" price of a security's trading range may be
     *
     * @return the raw integer, the value times ten to the power of LOW_INDICATION_PRICE_DECIMALS
     */
    public long lowIndicationPrice() {
        return Codec.getLongBE(buffer, offset + LOW_INDICATION_PRICE_OFFSET);
    }

    /**
     * Denotes the reason for the Trading Halt
     *
     * @return the value, or null when the protocol declares none for {@link #haltReasonRaw()}
     */
    public HaltReason haltReason() {
        return HaltReason.get(haltReasonRaw());
    }

    /**
     * Denotes the reason for the Trading Halt
     *
     * @return the value as it was sent
     */
    public char haltReasonRaw() {
        return (char) (buffer.getByte(offset + HALT_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ParticipantId participantId = participantId();
        if (participantId == null) {
            builder.append("participantId=").append(participantIdRaw());
        }
        else {
            builder.append("participantId=").append(participantId.name());
        }
        builder.append(", securitySymbol=").append(securitySymbol());
        FinraBestBidQuoteCondition finraBestBidQuoteCondition = finraBestBidQuoteCondition();
        if (finraBestBidQuoteCondition == null) {
            builder.append(", finraBestBidQuoteCondition=").append(finraBestBidQuoteConditionRaw());
        }
        else {
            builder.append(", finraBestBidQuoteCondition=").append(finraBestBidQuoteCondition.name());
        }
        builder.append(", finraBestBidPrice=").append(Long.toUnsignedString(finraBestBidPrice()));
        builder.append(", finraBestBidSize=").append(finraBestBidSize());
        builder.append(", finraBestBidMarketMakerId=").append(finraBestBidMarketMakerId());
        FinraBestOfferQuoteCondition finraBestOfferQuoteCondition = finraBestOfferQuoteCondition();
        if (finraBestOfferQuoteCondition == null) {
            builder.append(", finraBestOfferQuoteCondition=").append(finraBestOfferQuoteConditionRaw());
        }
        else {
            builder.append(", finraBestOfferQuoteCondition=").append(finraBestOfferQuoteCondition.name());
        }
        builder.append(", finraBestOfferPrice=").append(Long.toUnsignedString(finraBestOfferPrice()));
        builder.append(", finraBestOfferSize=").append(finraBestOfferSize());
        builder.append(", finraBestOfferMarketMakerId=").append(finraBestOfferMarketMakerId());
        FinraBboLuldIndicator finraBboLuldIndicator = finraBboLuldIndicator();
        if (finraBboLuldIndicator == null) {
            builder.append(", finraBboLuldIndicator=").append(finraBboLuldIndicatorRaw());
        }
        else {
            builder.append(", finraBboLuldIndicator=").append(finraBboLuldIndicator.name());
        }
        builder.append(", highIndicationPrice=").append(Long.toUnsignedString(highIndicationPrice()));
        builder.append(", lowIndicationPrice=").append(Long.toUnsignedString(lowIndicationPrice()));
        HaltReason haltReason = haltReason();
        if (haltReason == null) {
            builder.append(", haltReason=").append(haltReasonRaw());
        }
        else {
            builder.append(", haltReason=").append(haltReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
