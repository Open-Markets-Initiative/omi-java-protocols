package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.dispatch;

import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.Complex1SidedQuoteLongMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.Complex2SidedQuoteLongMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.ComplexFlexInstrumentMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.ComplexMarketDepthLongMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.ComplexNonFlexInstrumentMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.ComplexOrderAuctionMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.ComplexOrderExpositionMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.ComplexOrderTradeCancelMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.ComplexOrderTradeMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.ErrorMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.FlexOptionInstrumentMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.HeartbeatMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.LoginMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.NonFlexOptionInstrumentMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.Option1SidedQuoteLongMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.Option1SidedQuoteShortMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.Option2SidedQuoteLongMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.Option2SidedQuoteShortMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.OptionAuctionMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.OptionExpositionMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.OptionMarketDepthLongMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.OptionMarketDepthShortMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.OptionOpeningPriceMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.OptionRequestForQuoteMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.OptionTradeCancelMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.OptionTradeMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.RetransmissionLineStatusMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.RetransmissionRequestMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application.TradingStatusMessage;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LoginMessage loginMessage = new LoginMessage();

    private final RetransmissionRequestMessage retransmissionRequestMessage = new RetransmissionRequestMessage();

    private final RetransmissionLineStatusMessage retransmissionLineStatusMessage = new RetransmissionLineStatusMessage();

    private final HeartbeatMessage heartbeatMessage = new HeartbeatMessage();

    private final ErrorMessage errorMessage = new ErrorMessage();

    private final NonFlexOptionInstrumentMessage nonFlexOptionInstrumentMessage = new NonFlexOptionInstrumentMessage();

    private final FlexOptionInstrumentMessage flexOptionInstrumentMessage = new FlexOptionInstrumentMessage();

    private final ComplexNonFlexInstrumentMessage complexNonFlexInstrumentMessage = new ComplexNonFlexInstrumentMessage();

    private final ComplexFlexInstrumentMessage complexFlexInstrumentMessage = new ComplexFlexInstrumentMessage();

    private final OptionOpeningPriceMessage optionOpeningPriceMessage = new OptionOpeningPriceMessage();

    private final OptionMarketDepthLongMessage optionMarketDepthLongMessage = new OptionMarketDepthLongMessage();

    private final ComplexMarketDepthLongMessage complexMarketDepthLongMessage = new ComplexMarketDepthLongMessage();

    private final OptionMarketDepthShortMessage optionMarketDepthShortMessage = new OptionMarketDepthShortMessage();

    private final Option2SidedQuoteLongMessage option2SidedQuoteLongMessage = new Option2SidedQuoteLongMessage();

    private final Complex2SidedQuoteLongMessage complex2SidedQuoteLongMessage = new Complex2SidedQuoteLongMessage();

    private final Option2SidedQuoteShortMessage option2SidedQuoteShortMessage = new Option2SidedQuoteShortMessage();

    private final Option1SidedQuoteLongMessage option1SidedQuoteLongMessage = new Option1SidedQuoteLongMessage();

    private final Complex1SidedQuoteLongMessage complex1SidedQuoteLongMessage = new Complex1SidedQuoteLongMessage();

    private final Option1SidedQuoteShortMessage option1SidedQuoteShortMessage = new Option1SidedQuoteShortMessage();

    private final OptionRequestForQuoteMessage optionRequestForQuoteMessage = new OptionRequestForQuoteMessage();

    private final OptionTradeMessage optionTradeMessage = new OptionTradeMessage();

    private final OptionTradeCancelMessage optionTradeCancelMessage = new OptionTradeCancelMessage();

    private final ComplexOrderTradeMessage complexOrderTradeMessage = new ComplexOrderTradeMessage();

    private final ComplexOrderTradeCancelMessage complexOrderTradeCancelMessage = new ComplexOrderTradeCancelMessage();

    private final OptionAuctionMessage optionAuctionMessage = new OptionAuctionMessage();

    private final OptionExpositionMessage optionExpositionMessage = new OptionExpositionMessage();

    private final ComplexOrderAuctionMessage complexOrderAuctionMessage = new ComplexOrderAuctionMessage();

    private final ComplexOrderExpositionMessage complexOrderExpositionMessage = new ComplexOrderExpositionMessage();

    private final TradingStatusMessage tradingStatusMessage = new TradingStatusMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 1L) {
            loginMessage.wrap(buffer, offset, end);
            return loginMessage;
        }
        if (messageType == 5L) {
            retransmissionRequestMessage.wrap(buffer, offset, end);
            return retransmissionRequestMessage;
        }
        if (messageType == 8L) {
            retransmissionLineStatusMessage.wrap(buffer, offset, end);
            return retransmissionLineStatusMessage;
        }
        if (messageType == 9L) {
            heartbeatMessage.wrap(buffer, offset, end);
            return heartbeatMessage;
        }
        if (messageType == 12L) {
            errorMessage.wrap(buffer, offset, end);
            return errorMessage;
        }
        if (messageType == 20L) {
            nonFlexOptionInstrumentMessage.wrap(buffer, offset, end);
            return nonFlexOptionInstrumentMessage;
        }
        if (messageType == 21L) {
            flexOptionInstrumentMessage.wrap(buffer, offset, end);
            return flexOptionInstrumentMessage;
        }
        if (messageType == 25L) {
            complexNonFlexInstrumentMessage.wrap(buffer, offset, end);
            return complexNonFlexInstrumentMessage;
        }
        if (messageType == 26L) {
            complexFlexInstrumentMessage.wrap(buffer, offset, end);
            return complexFlexInstrumentMessage;
        }
        if (messageType == 58L) {
            optionOpeningPriceMessage.wrap(buffer, offset, end);
            return optionOpeningPriceMessage;
        }
        if (messageType == 30L) {
            optionMarketDepthLongMessage.wrap(buffer, offset, end);
            return optionMarketDepthLongMessage;
        }
        if (messageType == 40L) {
            complexMarketDepthLongMessage.wrap(buffer, offset, end);
            return complexMarketDepthLongMessage;
        }
        if (messageType == 32L) {
            optionMarketDepthShortMessage.wrap(buffer, offset, end);
            return optionMarketDepthShortMessage;
        }
        if (messageType == 50L) {
            option2SidedQuoteLongMessage.wrap(buffer, offset, end);
            return option2SidedQuoteLongMessage;
        }
        if (messageType == 60L) {
            complex2SidedQuoteLongMessage.wrap(buffer, offset, end);
            return complex2SidedQuoteLongMessage;
        }
        if (messageType == 52L) {
            option2SidedQuoteShortMessage.wrap(buffer, offset, end);
            return option2SidedQuoteShortMessage;
        }
        if (messageType == 70L) {
            option1SidedQuoteLongMessage.wrap(buffer, offset, end);
            return option1SidedQuoteLongMessage;
        }
        if (messageType == 80L) {
            complex1SidedQuoteLongMessage.wrap(buffer, offset, end);
            return complex1SidedQuoteLongMessage;
        }
        if (messageType == 72L) {
            option1SidedQuoteShortMessage.wrap(buffer, offset, end);
            return option1SidedQuoteShortMessage;
        }
        if (messageType == 59L) {
            optionRequestForQuoteMessage.wrap(buffer, offset, end);
            return optionRequestForQuoteMessage;
        }
        if (messageType == 90L) {
            optionTradeMessage.wrap(buffer, offset, end);
            return optionTradeMessage;
        }
        if (messageType == 91L) {
            optionTradeCancelMessage.wrap(buffer, offset, end);
            return optionTradeCancelMessage;
        }
        if (messageType == 95L) {
            complexOrderTradeMessage.wrap(buffer, offset, end);
            return complexOrderTradeMessage;
        }
        if (messageType == 96L) {
            complexOrderTradeCancelMessage.wrap(buffer, offset, end);
            return complexOrderTradeCancelMessage;
        }
        if (messageType == 100L) {
            optionAuctionMessage.wrap(buffer, offset, end);
            return optionAuctionMessage;
        }
        if (messageType == 101L) {
            optionExpositionMessage.wrap(buffer, offset, end);
            return optionExpositionMessage;
        }
        if (messageType == 105L) {
            complexOrderAuctionMessage.wrap(buffer, offset, end);
            return complexOrderAuctionMessage;
        }
        if (messageType == 106L) {
            complexOrderExpositionMessage.wrap(buffer, offset, end);
            return complexOrderExpositionMessage;
        }
        if (messageType == 110L) {
            tradingStatusMessage.wrap(buffer, offset, end);
            return tradingStatusMessage;
        }
        return null;
    }
}
